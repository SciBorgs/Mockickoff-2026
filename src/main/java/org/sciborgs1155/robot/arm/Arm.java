package org.sciborgs1155.robot.arm;

import static edu.wpi.first.units.Units.*;
import static org.sciborgs1155.robot.arm.ArmConstants.*;

import edu.wpi.first.epilogue.Logged;
import edu.wpi.first.epilogue.NotLogged;
import edu.wpi.first.math.MathUtil;
import edu.wpi.first.math.controller.ArmFeedforward;
import edu.wpi.first.math.controller.ProfiledPIDController;
import edu.wpi.first.math.geometry.Pose3d;
import edu.wpi.first.math.geometry.Rotation3d;
import edu.wpi.first.math.trajectory.TrapezoidProfile;
import edu.wpi.first.networktables.DoubleEntry;
import edu.wpi.first.units.measure.Angle;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import java.util.function.DoubleSupplier;
import org.sciborgs1155.lib.Tuning;
import org.sciborgs1155.robot.Robot;

public class Arm extends SubsystemBase implements AutoCloseable {
  private final ArmIO hardware;

  @Logged
  private final ProfiledPIDController fb =
      new ProfiledPIDController(
          K_P,
          K_I,
          K_V,
          new TrapezoidProfile.Constraints(
              MAX_VELOCITY.in(RadiansPerSecond), MAX_ACCEL.in(RadiansPerSecondPerSecond)));

  private final ArmFeedforward ff = new ArmFeedforward(K_S, K_G, K_V, K_A);

  @NotLogged private final DoubleEntry s = Tuning.entry("/Robot/tuning/arm/kS", K_S);
  @NotLogged private final DoubleEntry g = Tuning.entry("/Robot/tuning/arm/kG", K_G);
  @NotLogged private final DoubleEntry v = Tuning.entry("/Robot/tuning/arm/kV", K_V);
  @NotLogged private final DoubleEntry a = Tuning.entry("/Robot/tuning/arm/kA", K_A);

  /**
   * @return create Arm
   */
  public static Arm create() {
    return new Arm(Robot.isReal() ? new RealArm() : new SimArm()); // determines which arm to use
  }

  /**
   * @return no Arm
   */
  public static Arm none() {
    return new Arm(new NoArm());
  }

  /**
   * Constructor.
   *
   * @param hardware : The ArmIO object (real/simulated/nonexistent) that will be operated on.
   */
  public Arm(ArmIO hardware) {
    this.hardware = hardware;

    fb.setTolerance(POSITION_TOLERANCE.in(Radians));
    fb.reset(position());
    fb.setGoal(DEFAULT_ANGLE.in(Radians));
    fb.enableContinuousInput(-Math.PI, Math.PI);

    setDefaultCommand(goTo(this::position).withName("don't move"));
  }

  /**
   * @return The position in radians.
   */
  @Logged
  public double position() {
    return hardware.position();
  }

  /**
   * @param volts
   */
  public void setVoltage(double volts) {
    hardware.setVoltage(volts);
  }

  /**
   * @return pose of the arm centered
   */
  @Logged
  public Pose3d pose() {
    return new Pose3d(AXLE_FROM_CHASSIS, new Rotation3d(0, hardware.position(), -Math.PI / 2));
  }

  /**
   * @return boolean
   */
  public boolean atGoal() {
    return atPosition(fb.getGoal().position);
  }

  /**
   * @return The position in radians/sec.
   */
  @Logged
  public double velocity() {
    return hardware.velocity();
  }

  /**
   * @return pid setpoint
   */
  @Logged
  public double positionSetpoint() {
    return fb.getSetpoint().position;
  }

  /**
   * @return velocity setpoint
   */
  @Logged
  public double velocitySetpoint() {
    return fb.getSetpoint().velocity;
  }

  /**
   * @param radians The position, in radians.
   * @return True if the arm's position is close enough to a given position, False if it isn't.
   */
  public boolean atPosition(double radians) {
    return Math.abs(radians - position()) < POSITION_TOLERANCE.in(Radians);
  }

  /** Moves the arm towards a specified goal angle. */
  public Command goTo(Angle goal) {
    return goTo(() -> goal.in(Radians)).withName("moving to angle");
  }

  /** Moves the arm towards a goal in radians */
  public Command goTo(DoubleSupplier goal) {
    return run(() -> { // bad practice to use run() here, but it works for now
          double lastVelocity = fb.getSetpoint().velocity;
          double position = position();
          double feedback =
              fb.calculate(
                  position,
                  MathUtil.clamp(goal.getAsDouble(), MIN_ANGLE.in(Radians), MAX_ANGLE.in(Radians)));
          double feedforward =
              ff.calculateWithVelocities(position, lastVelocity, fb.getSetpoint().velocity);
          hardware.setVoltage(feedback + feedforward);
        })
        .withName("Moving Arm To: " + goal.toString() + " radians");
  }

  /**
   * @Override public void periodic() { if (TUNING) { kS = s.get(); kG = g.get(); kV = v.get(); kA =
   * a.get(); ff = new ArmFeedforward(kS, kG, kV, kA); } }
   */

  //
  @Override
  public void close() throws Exception {
    hardware.close();
  }
}
