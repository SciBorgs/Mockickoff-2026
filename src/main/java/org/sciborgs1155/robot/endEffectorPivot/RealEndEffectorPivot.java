package org.sciborgs1155.robot.endeffectorpivot;

import static edu.wpi.first.units.Units.Amps;
import static org.sciborgs1155.robot.Ports.EndEffector.*;
import static org.sciborgs1155.robot.endeffectorpivot.EndEffectorPivotConstants.*;

import com.ctre.phoenix6.configs.CANcoderConfiguration;
import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.hardware.CANcoder;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.NeutralModeValue;
import com.ctre.phoenix6.signals.SensorDirectionValue;
import edu.wpi.first.units.measure.Angle;
import edu.wpi.first.units.measure.AngularVelocity;
import org.sciborgs1155.lib.FaultLogger;
import org.sciborgs1155.lib.TalonUtils;

public class RealEndEffectorPivot implements EndEffectorPivotIO {
  private final TalonFX motor;
  private final TalonFXConfiguration motorConfig;
  private final CANcoder encoder;
  private final CANcoderConfiguration encoderConfig;

  /** Motor Configurations */
  public RealEndEffectorPivot() {
    motor = new TalonFX(END_EFFECTOR_PIVOT);
    motorConfig = new TalonFXConfiguration();
    encoder = new CANcoder(ENCODER);
    encoderConfig = new CANcoderConfiguration();

    motorConfig.CurrentLimits.StatorCurrentLimit = STATOR_LIMIT.in(Amps);
    motorConfig.CurrentLimits.SupplyCurrentLimit = SUPPLY_LIMIT.in(Amps);
    motorConfig.MotorOutput.NeutralMode = NeutralModeValue.Brake;

    // change later if needed
    encoderConfig.MagnetSensor.MagnetOffset = 0.0;
    encoderConfig.MagnetSensor.SensorDirection = SensorDirectionValue.CounterClockwise_Positive;
    encoderConfig.MagnetSensor.AbsoluteSensorDiscontinuityPoint = 0.5;

    encoder.getConfigurator().apply(encoderConfig);
    motor.getConfigurator().apply(motorConfig);
    FaultLogger.register(motor);
    FaultLogger.register(encoder);
    TalonUtils.addMotor(motor);
  }

  @Override
  public void setVoltage(double voltage) {
    motor.setVoltage(voltage);
  }

  @Override
  public Angle position() {
    return encoder.getPosition().getValue();
  }

  @Override
  public AngularVelocity velocity() {
    return encoder.getVelocity().getValue();
  }

  @Override
  public void close() throws Exception {
    motor.close();
    encoder.close();
  }
}
