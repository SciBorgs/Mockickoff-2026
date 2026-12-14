package org.sciborgs1155.robot.endEffectorPivot;

import static edu.wpi.first.units.Units.Amps;
import static org.sciborgs1155.robot.endEffectorPivot.EndEffectorConstants.*;

import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.InvertedValue;
import com.ctre.phoenix6.signals.NeutralModeValue;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import org.sciborgs1155.lib.SimpleMotor;
import org.sciborgs1155.robot.Ports;
import org.sciborgs1155.robot.Robot;

public class EndEffector extends SubsystemBase implements AutoCloseable {

  private final SimpleMotor hardware;

  public EndEffector(SimpleMotor hardware) {
    this.hardware = hardware;
    setDefaultCommand(hold());
  }

  public static EndEffector create() {
    return Robot.isReal() ? new EndEffector(realMotor()) : none();
  }

  /**
   * @return Simple Motors
   */
  public static SimpleMotor realMotor() {
    final TalonFX motor = new TalonFX(Ports.EndEffector.END_EFFECTOR_MOTOR);
    TalonFXConfiguration config = new TalonFXConfiguration();
    config.CurrentLimits.SupplyCurrentLimit = CURRENT_LIMIT.in(Amps);
    config.MotorOutput.NeutralMode = NeutralModeValue.Brake;
    config.MotorOutput.Inverted = InvertedValue.CounterClockwise_Positive;
    config.Feedback.SensorToMechanismRatio = GEARING;
    return SimpleMotor.talon(motor, config);
  }

  /**
   * @return EndEffector without simple motors
   */
  public static EndEffector none() {
    return new EndEffector(SimpleMotor.none());
  }

  /**
   * @param power Power
   * @return start the motors
   */
  public Command spin(double power) {
    return run(() -> hardware.set(power));
  }

  /**
   * @return makes motors spin to grab intake
   */
  public Command grab() {
    return spin(END_EFFECTOR_GRAB_POWER);
  }

  /**
   * @return gently makes motors spin to hold on
   */
  public Command hold() {
    return spin(END_EFFECTOR_HOLD_POWER);
  }

  /**
   * @return spins outward to palce
   */
  public Command place() {
    return spin(-END_EFFECTOR_GRAB_POWER);
  }

  public Command score() {
    return spin(1);
  }

  /**
   * @return stops motors
   */
  public Command stop() {
    return spin(0);
  }

  /** closes hardware */
  @Override
  public void close() throws Exception {
    hardware.close();
  }
}
