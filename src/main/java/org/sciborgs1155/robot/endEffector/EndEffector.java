package org.sciborgs1155.robot.endEffector;

import static edu.wpi.first.units.Units.Amps;
import static org.sciborgs1155.robot.endEffector.EndEffectorConstants.*;

import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.InvertedValue;
import com.ctre.phoenix6.signals.NeutralModeValue;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import org.sciborgs1155.lib.SimpleMotor;
import org.sciborgs1155.robot.Ports;

public class EndEffector extends SubsystemBase implements AutoCloseable {

  private final SimpleMotor hardware;

  public EndEffector(SimpleMotor hardware) {
    this.hardware = hardware;
  }

  public static SimpleMotor realMotor() {
    final TalonFX motor = new TalonFX(Ports.EndEffector.END_EFFECTOR_MOTOR);
    TalonFXConfiguration config = new TalonFXConfiguration();
    config.CurrentLimits.SupplyCurrentLimit = CURRENT_LIMIT.in(Amps);
    config.MotorOutput.NeutralMode = NeutralModeValue.Brake;
    config.MotorOutput.Inverted = InvertedValue.CounterClockwise_Positive;
    config.Feedback.SensorToMechanismRatio = GEARING;
    return SimpleMotor.talon(motor, config);
  }

  public static EndEffector none() {
    return new EndEffector(SimpleMotor.none());
  }

  @Override
  public void close() throws Exception {
    throw new UnsupportedOperationException("Unimplemented method 'close'");
  }
}
