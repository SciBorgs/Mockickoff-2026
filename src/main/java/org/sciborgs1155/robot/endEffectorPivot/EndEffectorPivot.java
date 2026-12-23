package org.sciborgs1155.robot.endeffectorpivot;

import static edu.wpi.first.units.Units.Radians;
import static edu.wpi.first.units.Units.RadiansPerSecond;
import static edu.wpi.first.units.Units.RadiansPerSecondPerSecond;
import static org.sciborgs1155.robot.Constants.*;
import static org.sciborgs1155.robot.endeffectorpivot.EndEffectorPivotConstants.A;
import static org.sciborgs1155.robot.endeffectorpivot.EndEffectorPivotConstants.D;
import static org.sciborgs1155.robot.endeffectorpivot.EndEffectorPivotConstants.G;
import static org.sciborgs1155.robot.endeffectorpivot.EndEffectorPivotConstants.I;
import static org.sciborgs1155.robot.endeffectorpivot.EndEffectorPivotConstants.MAX_ACCEL;
import static org.sciborgs1155.robot.endeffectorpivot.EndEffectorPivotConstants.MAX_ANGLE;
import static org.sciborgs1155.robot.endeffectorpivot.EndEffectorPivotConstants.MAX_VELOCITY;
import static org.sciborgs1155.robot.endeffectorpivot.EndEffectorPivotConstants.MIN_ANGLE;
import static org.sciborgs1155.robot.endeffectorpivot.EndEffectorPivotConstants.P;
import static org.sciborgs1155.robot.endeffectorpivot.EndEffectorPivotConstants.POSITION_TOLERANCE;
import static org.sciborgs1155.robot.endeffectorpivot.EndEffectorPivotConstants.S;
import static org.sciborgs1155.robot.endeffectorpivot.EndEffectorPivotConstants.V;

import edu.wpi.first.epilogue.Logged;
import edu.wpi.first.math.MathUtil;
import edu.wpi.first.math.controller.ArmFeedforward;
import edu.wpi.first.math.controller.ProfiledPIDController;
import edu.wpi.first.math.trajectory.TrapezoidProfile.Constraints;
import edu.wpi.first.networktables.DoubleEntry;
import edu.wpi.first.units.measure.Angle;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import java.util.Optional;
import java.util.function.DoubleSupplier;
import org.sciborgs1155.lib.LoggingUtils;
import org.sciborgs1155.lib.Tuning;
import org.sciborgs1155.robot.Robot;

public class EndEffectorPivot extends SubsystemBase implements AutoCloseable {
  private final EndEffectorPivotIO hardware;
  private final ProfiledPIDController pid =
      new ProfiledPIDController(
          P,
          I,
          D,
          new Constraints(
              MAX_VELOCITY.in(RadiansPerSecond),
              MAX_ACCEL.in(RadiansPerSecondPerSecond))); // change later

  private final ArmFeedforward ff = new ArmFeedforward(S, G, V, A);

  private final DoubleEntry tuningP = Tuning.entry("Robot/tuning/endeffector/P", P);
  private final DoubleEntry tuningI = Tuning.entry("Robot/tuning/endeffector/I", I);
  private final DoubleEntry tuningD = Tuning.entry("Robot/tuning/endeffector/D", D);
  private final DoubleEntry tuningS = Tuning.entry("Robot/tuning/endeffector/S", S);
  private final DoubleEntry tuningG = Tuning.entry("Robot/tuning/endeffector/G", G);
  private final DoubleEntry tuningV = Tuning.entry("Robot/tuning/endeffector/V", V);
  private final DoubleEntry tuningA = Tuning.entry("Robot/tuning/endeffector/A", A);

  /** Pivot Constructor */
  public EndEffectorPivot(EndEffectorPivotIO hardware) {
    this.hardware = hardware;

    pid.setTolerance(POSITION_TOLERANCE.in(Radians));
    pid.reset(0);
    setDefaultCommand(goTo(() -> 0));
  }

  /**
   * @return new end effector subsystem
   */
  public static EndEffectorPivot create() {
    return new EndEffectorPivot(
        Robot.isReal() ? new RealEndEffectorPivot() : new SimEndEffectorPivot());
  }

  /**
   * @return end effector with no interface
   */
  public static EndEffectorPivot none() {
    return new EndEffectorPivot(new NoEndEffectorPivot());
  }

  /**
   * @param angle angle goal for end effector reach
   */
  public void update(double angle) {
    double rads = MathUtil.clamp(angle, MIN_ANGLE.in(Radians), MAX_ANGLE.in(Radians));
    double pidVolts = pid.calculate(hardware.position().in(Radians), rads);
    double feedForwardVolts = ff.calculate(pid.getSetpoint().position, pid.getSetpoint().velocity);
    hardware.setVoltage(pidVolts + feedForwardVolts);
  }

  /**
   * @param angle angle goal for end effector to reach
   * @return Command to go to desired angle
   */
  public Command goTo(DoubleSupplier angle) {
    return run(() -> update(angle.getAsDouble())).withName("go to angle");
  }

  /**
   * @param angle goal for end effector
   * @return goTo command
   */
  public Command goTo(Angle angle) {
    return goTo(() -> angle.in(Radians));
  }

  /**
   * @return position
   */
  @Logged
  public double position() {
    return hardware.position().in(Radians);
  }

  /**
   * @return velocity
   */
  @Logged
  public double velocity() {
    return hardware.velocity().in(RadiansPerSecond);
  }

  /**
   * @param angle desired angle
   * @return boolean value depending if end effector is at position
   */
  public boolean atPosition(double angle) {
    return Math.abs(angle - position()) < POSITION_TOLERANCE.in(Radians);
  }

  /**
   * @return boolean value depending if at goal
   */
  @Logged
  public boolean atGoal() {
    return pid.atGoal();
  }

  @Override
  public void periodic() {
    if (TUNING) {
      pid.setP(tuningP.get());
      pid.setI(tuningI.get());
      pid.setD(tuningD.get());
      ff.setKg(tuningG.get());
      ff.setKa(tuningA.get());
      ff.setKv(tuningV.get());
      ff.setKs(tuningS.get());
    }
    LoggingUtils.log(
        "/Robot/endeffectorPivot/command",
        Optional.ofNullable(getCurrentCommand()).map(Command::getName).orElse("none"));
  }

  /**
   * @return Setpoint
   */
  @Logged
  public double angleSetpoint() {
    return pid.getSetpoint().position;
  }

  /**
   * @return Goal
   */
  @Logged
  public double goal() {
    return pid.getGoal().position;
  }

  @Override
  public void close() throws Exception {
    hardware.close();
  }
}
