package org.sciborgs1155.robot.endEffectorPivot;

import static edu.wpi.first.units.Units.Amps;
import static edu.wpi.first.units.Units.Radians;
import static edu.wpi.first.units.Units.RadiansPerSecond;
import static org.sciborgs1155.robot.endEffectorPivot.EndEffectorPivotConstants.*;

import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.NeutralModeValue;
import edu.wpi.first.units.measure.Angle;
import edu.wpi.first.units.measure.AngularVelocity;
import org.sciborgs1155.lib.FaultLogger;
import org.sciborgs1155.lib.TalonUtils;
import org.sciborgs1155.robot.Ports.EndEffector;

public class RealEndEffectorPivot implements EndEffectorPivotIO {
  private final TalonFX motor;
  private final TalonFXConfiguration config;

  public RealEndEffectorPivot() {
    motor = new TalonFX(EndEffector.END_EFFECTOR_WRIST);
    config = new TalonFXConfiguration();

    config.CurrentLimits.StatorCurrentLimit = STATOR_LIMIT.in(Amps);
    config.CurrentLimits.SupplyCurrentLimit = SUPPLY_LIMIT.in(Amps);
    config.MotorOutput.NeutralMode = NeutralModeValue.Brake;
    config.Feedback.SensorToMechanismRatio = GEARING;

    motor.getConfigurator().apply(config);
    FaultLogger.register(motor);
    TalonUtils.addMotor(motor);
  }

  @Override
  public void setVoltage(double voltage) {
    motor.setVoltage(voltage);
  }

  @Override
  public Angle position() {
    return Radians.of(motor.getPosition().getValue().in(Radians));
  }

  @Override
  public AngularVelocity velocity() {
    return RadiansPerSecond.of(motor.getVelocity().getValue().in(RadiansPerSecond));
  }

  @Override
  public void resetPosition() {
    motor.setPosition(0);
  }

  @Override
  public void close() throws Exception {
    motor.close();
  }
}
