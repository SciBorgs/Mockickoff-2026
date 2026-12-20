package org.sciborgs1155.robot.shooter;

import org.sciborgs1155.lib.FaultLogger;
import org.sciborgs1155.lib.InputStream;
import org.sciborgs1155.lib.LoggingUtils;
import org.sciborgs1155.lib.Tuning;

import edu.wpi.first.epilogue.Logged;
import edu.wpi.first.epilogue.NotLogged;
import edu.wpi.first.math.MathUtil;
import edu.wpi.first.math.controller.ProfiledPIDController;
import edu.wpi.first.math.controller.SimpleMotorFeedforward;
import edu.wpi.first.math.trajectory.TrapezoidProfile;
import edu.wpi.first.networktables.DoubleEntry;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import edu.wpi.first.wpilibj2.command.sysid.SysIdRoutine;
import edu.wpi.first.wpilibj2.command.sysid.SysIdRoutine.Direction;


import static edu.wpi.first.units.Units.RadiansPerSecond;
import static edu.wpi.first.units.Units.Seconds;
import static edu.wpi.first.units.Units.Volts;
import static org.sciborgs1155.robot.Constants.TUNING;
import static org.sciborgs1155.robot.Constants.PERIOD;

import static org.sciborgs1155.robot.shooter.ShooterConstants.*;
import static org.sciborgs1155.robot.shooter.ShooterConstants.ControlConstants.*;

import java.util.function.DoubleSupplier;

import org.sciborgs1155.robot.Robot;

public class Shooter extends SubsystemBase implements AutoCloseable{
    
    private final WheelIO hardware;

    @Logged
    private final ProfiledPIDController controller = 
        new ProfiledPIDController(P, I, D, new TrapezoidProfile.Constraints(MAX_VELOCITY.in(RadiansPerSecond), MAX_ACCELERATION));

    private final SimpleMotorFeedforward feedforward =
        new SimpleMotorFeedforward(S, V, A, PERIOD.in(Seconds));

    private final SysIdRoutine characterization;

    @NotLogged private final DoubleEntry tuningP = Tuning.entry("Robot/tuning/slapdown/tuningP", P);
    @NotLogged private final DoubleEntry tuningI = Tuning.entry("Robot/tuning/slapdown/tuningI", I);
    @NotLogged private final DoubleEntry tuningD = Tuning.entry("Robot/tuning/slapdown/tuningD", D);
    @NotLogged private final DoubleEntry tuningS = Tuning.entry("Robot/tuning/slapdown/tuningS", S);
    @NotLogged private final DoubleEntry tuningG = Tuning.entry("Robot/tuning/slapdown/tuningG", G);
    @NotLogged private final DoubleEntry tuningV = Tuning.entry("Robot/tuning/slapdown/tuningV", V);
    @NotLogged private final DoubleEntry tuningA = Tuning.entry("Robot/tuning/slapdown/tuningA", A);

    /**
     * returns shooter subsystem
     * @return creates real or simulated shooter based on whether robot is real or not
    */
    public static Shooter create() {
        return Robot.isReal() ? new Shooter(new RealWheel()) : new Shooter(new SimWheel());
    }


    /**
     * returns shooter subsystem
     * @return blank shooter
    */
    public static Shooter none() {
        return new Shooter(new NoWheel());
    }

    /**
     * sets shooter default command and PID tolerance
     * @param hardware takes wheelIO class
    */
    public Shooter(WheelIO hardware) {
        this.hardware = hardware;

        controller.setTolerance(VELOCITY_TOLERANCE.in(RadiansPerSecond));

        characterization = 
            new SysIdRoutine(
                new SysIdRoutine.Config(), // <- default configs rn.
                new SysIdRoutine.Mechanism(
                    v -> hardware.setVoltage(v.in(Volts)), null, this, "shooter"));
    
        SmartDashboard.putData(
            "Robot/shooter/shooter quasistatic backward",
            characterization.quasistatic(Direction.kReverse));
        SmartDashboard.putData(
            "Robot/shooter/shooter quasistatic forward",
            characterization.quasistatic(Direction.kForward));
        SmartDashboard.putData(
            "Robot/shooter/shooter dynamic backward", characterization.dynamic(Direction.kReverse));
        SmartDashboard.putData(
            "Robot/shooter/shooter dynamic forward", characterization.dynamic(Direction.kForward));

        setDefaultCommand(idleShooter());
    }

    /**
     * updates velocity  setpoint of motor
     * @param velocitySetpoint value of velocity setpoint (rads/s)
     * @param noDeceleration "If true, sends no negative voltage, using power to break the motor. it'll
     *      at most just let it coast."
     */

    public void update(double velocitySetpoint, boolean noDeceleration){
        double velocity = 
            MathUtil.clamp(velocitySetpoint, -MAX_VELOCITY.in(RadiansPerSecond), MAX_VELOCITY.in(RadiansPerSecond));
        double lastVelocity = controller.getSetpoint().position;

        double pidVolts = controller.calculate(velocity(), velocity);
        double ffVolts = 
            feedforward.calculateWithVelocities(lastVelocity, controller.getSetpoint().position);
        double volts = MathUtil.clamp(pidVolts + ffVolts, -MAX_VOLTAGE, MAX_VOLTAGE);

        hardware.setVoltage(noDeceleration ? Math.max(0, volts) : volts);
    }

    /**
     * update velocity setpoint of motor
     * @param velocitySetpoint value of velocity setpoint (rads / s
    */
    public void update(double velocitySetpoint) {
        update(velocitySetpoint, false);
    }

    /**
     * 
     * @return setpoint of controller
    */

    @Logged
    public double setpoint(){
        return controller.getSetpoint().position;
    }
    /**
     * @return velocity of shooter (rads / sec)
    */
    @Logged
    public double velocity() {
        return hardware.velocity();
    }

    /** checks PID position of velocity setpoint
     * 
     * @return PID position of velocity setpoint
    */
    @Logged
    public boolean atSetpoint() {
        return controller.atSetpoint();
    }   

    /**
     * 
     * @param velocity
     * @return if the velocity is within tolerance range
    */

    public boolean atVelocity(double velocity) {
        return Math.abs(velocity - velocity()) < VELOCITY_TOLERANCE.in(RadiansPerSecond);
    }

    /**
     * run shooter with specified velocity
     * @param velocity desired velocity as double supplier
     * @return command to set  velocity
    */
    public Command runShooter(DoubleSupplier velocity) {
        return run(() -> update(velocity.getAsDouble())).withName("running shooter");
    }

    /**
     * runs shooter with specified velocity
     * @param velocity desired velocity as double
     * @return command to set velocity
     */
    public Command runShooter(double velocity) {
        return runShooter(() -> velocity);
    }

    /**
     * idles shooter. keeps velocity above idle_velocity
     * @return
     */
    public Command idleShooter() {
        return run(() -> update(IDLE_VELOCITY.in(RadiansPerSecond), true)).withName("Idle");
    }

    /**
     * manual control of shooter w/ controller
     * 
     * @param input controller value for manual control
     * 
     */
    public Command manualShooter(InputStream input) {
        return runShooter(
                input
                    .deadband(.15, 1)
                    .scale(MAX_VELOCITY.in(RadiansPerSecond))
                    .scale(PERIOD.in(Seconds))
                    .add(() -> controller.getSetpoint().position))
            .withName("manual shooter");
    }

  /**
   * test command to see if subsystem works
   *
   * @param goal The velocity goal.
   */
    public Command systemsCheck(double goal) {
        return runShooter(goal)
            .until(() -> atSetpoint())
            .withTimeout(5)
            .andThen(
                FaultLogger.reportEquals(
                    "Shooter Syst Check Speed",
                    () -> goal,
                    this::velocity,
                    VELOCITY_TOLERANCE.in(RadiansPerSecond)));
    }
    public Command systemsCheck() {
        return systemsCheck(200);
    }

    @Override
    public void close() throws Exception {
        hardware.close();
    }

    @Override
    public void periodic(){
        var cmd = getCurrentCommand();
        LoggingUtils.log("Robot/shooter/current command", cmd != null ? cmd.getName() : "None");
        if (TUNING) {
        controller.setP(tuningP.get());
        controller.setI(tuningI.get());
        controller.setD(tuningD.get());
        feedforward.setKs(tuningS.get());
        feedforward.setKv(tuningV.get());
        feedforward.setKa(tuningA.get());
        }
    }
}