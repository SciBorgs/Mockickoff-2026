package org.sciborgs1155.robot.slapdown;

import static edu.wpi.first.units.Units.*;
import static org.sciborgs1155.robot.Ports.Intake.INTAKE_MOTOR;
import static org.sciborgs1155.robot.slapdown.SlapdownConstants.*;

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

public class RealSlapdown implements SlapdownIO {

  private final SparkFlex slapdownMotor;
  private final SparkFlexConfig config;
  private final RelativeEncoder encoder;

  /** Constructs RealSlapdown, instantiates and applies config using Constants file */
  public RealSlapdown() {
    slapdownMotor = new SparkFlex(INTAKE_MOTOR, MotorType.kBrushless);

    encoder = slapdownMotor.getEncoder();

    config = new SparkFlexConfig();

    config.inverted(true); // will delete this if motor doen't need to be inverted (look at CAD)
    config.smartCurrentLimit((int) STATOR_LIMIT.in(Amps));
    config.idleMode(IdleMode.kBrake);

    slapdownMotor.configure(config, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);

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
        encoder.getPosition()
            / GEARING; // gear ratio to covert motor rotations to physical rotations
    return Radians.of(position * 2 * Math.PI);
  }

  /**
   * @return intake velocity in radians per second
   *     <p>params: none
   */
  @Override
  public AngularVelocity getVelocity() {
    return RadiansPerSecond.of(encoder.getVelocity() / GEARING * 2 * Math.PI / 60.0);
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
