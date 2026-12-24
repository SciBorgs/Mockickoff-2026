package org.sciborgs1155.robot.endeffectorhold;

import static edu.wpi.first.units.Units.Amps;
import static org.sciborgs1155.robot.endeffectorhold.EndEffectorHoldConstants.*;

import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.InvertedValue;
import com.ctre.phoenix6.signals.NeutralModeValue;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import org.sciborgs1155.lib.SimpleMotor;
import org.sciborgs1155.robot.Ports;
import org.sciborgs1155.robot.Robot;

public class EndEffectorHold extends SubsystemBase implements AutoCloseable {

  private final SimpleMotor hardware;

  /** Constructor */
  public EndEffectorHold(SimpleMotor hardware) {
    this.hardware = hardware;
    setDefaultCommand(hold());
  }

  /** Creates a new end effector hold depending on robot state */
  public static EndEffectorHold create() {
    return Robot.isReal() ? new EndEffectorHold(realMotor()) : none();
  }

  /**
   * @return Simple Motors
   */
  public static SimpleMotor realMotor() {
    final TalonFX motor = new TalonFX(Ports.EndEffector.END_EFFECTOR_HOLD);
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
  public static EndEffectorHold none() {
    return new EndEffectorHold(SimpleMotor.none());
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
    return spin(END_EFFECTOR_GRAB_POWER).withName("grab");
  }

  /**
   * @return spins outward to outtake
   */
  public Command outtake() {
    return spin(-END_EFFECTOR_GRAB_POWER).withName("outtake");
  }

  /**
   * @return stops motors
   */
  public Command stop() {
    return spin(0);
  }

  /**
   * @return spins gently to hold
   */
  public Command hold() {
    return spin(END_EFFECTOR_HOLD_POWER).withName("hold");
  }

  /** closes hardware */
  @Override
  public void close() throws Exception {
    hardware.close();
  }
}
