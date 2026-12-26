package org.sciborgs1155.robot.slapdown;

import static edu.wpi.first.units.Units.*;
import static org.sciborgs1155.robot.Ports.Intake.INTAKE_MOTOR;
import static org.sciborgs1155.robot.slapdown.SlapdownConstants.*;

import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.InvertedValue;
import com.ctre.phoenix6.signals.NeutralModeValue;
import com.revrobotics.PersistMode;
import com.revrobotics.RelativeEncoder;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.SparkFlex;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import com.revrobotics.spark.config.SparkFlexConfig;
import edu.wpi.first.units.measure.Angle;
import edu.wpi.first.units.measure.AngularVelocity;
import org.sciborgs1155.lib.FaultLogger;
import org.sciborgs1155.lib.TalonUtils;

public class RealSlapdown implements SlapdownIO {

  private final TalonFX slapdownMotor;
  private final TalonFXConfiguration config;

  /** Constructs RealSlapdown, instantiates and applies config using Constants file */
  public RealSlapdown() {
    slapdownMotor = new TalonFX(INTAKE_MOTOR);

    config = new TalonFXConfiguration();

    config.CurrentLimits.StatorCurrentLimit = (int) STATOR_LIMIT.in(Amps);
    config.MotorOutput.NeutralMode = NeutralModeValue.Brake;
    config.MotorOutput.Inverted = InvertedValue.CounterClockwise_Positive; // Idk if it's inverted or not

    slapdownMotor.getConfigurator().apply(config);

    TalonUtils.addMotor(slapdownMotor);
    FaultLogger.register(slapdownMotor);
  }

  /** Sets voltage */
  @Override
  public void setVoltage(double voltage) {
    slapdownMotor.setVoltage(voltage);
  }

  /**
   * @return position of intake in radians
   *     <p>params: none
   */
  @Override
  public Angle getPosition() {
    double position =
        slapdownMotor.getPosition().getValueAsDouble()
            / GEARING; // gear ratio to covert motor rotations to physical rotations
    return Radians.of(position * 2 * Math.PI);
  }

  /**
   * @return intake velocity in radians per second
   *     <p>params: none
   */
  @Override
  public AngularVelocity getVelocity() {
    return RadiansPerSecond.of(slapdownMotor.getVelocity().getValueAsDouble() / GEARING * 2 * Math.PI);
  }

  /**
   * @return sets Slapdown to stop(0.0 volts)
   */
  public void stop() {
    slapdownMotor.setVoltage(0.0);
  }

  @Override
  public void close() {
    slapdownMotor.close();
  }

  @Override
  public boolean atPosition(double target) {
    return Math.abs(getPosition().in(Radians) - target) <= POSITION_TOLERANCE.in(Radians);
  }
}
