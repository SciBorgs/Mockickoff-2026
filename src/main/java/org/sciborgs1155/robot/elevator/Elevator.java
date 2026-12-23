package org.sciborgs1155.robot.elevator;
import org.sciborgs1155.robot.Constants;
import org.sciborgs1155.robot.Robot;
import org.sciborgs1155.robot.elevator.ElevatorConstants.Level;
import org.sciborgs1155.lib.InputStream;

import static org.sciborgs1155.robot.elevator.ElevatorConstants.P;
import static org.sciborgs1155.robot.elevator.ElevatorConstants.POSITION_TOLERANCE;
import static org.sciborgs1155.robot.elevator.ElevatorConstants.I;
import static org.sciborgs1155.robot.elevator.ElevatorConstants.D;
import static org.sciborgs1155.robot.elevator.ElevatorConstants.S;
import static org.sciborgs1155.robot.elevator.ElevatorConstants.V;

import java.util.Optional;
import java.util.function.DoubleSupplier;

import org.sciborgs1155.lib.Tuning;

import static org.sciborgs1155.robot.elevator.ElevatorConstants.G;
import static org.sciborgs1155.robot.elevator.ElevatorConstants.A;
import static org.sciborgs1155.robot.elevator.ElevatorConstants.MAX_ACCEL;
import static org.sciborgs1155.robot.elevator.ElevatorConstants.MAX_EXTENSION;
import static org.sciborgs1155.robot.elevator.ElevatorConstants.MAX_VELOCITY;
import static org.sciborgs1155.robot.elevator.ElevatorConstants.MIN_EXTENSION;
import static edu.wpi.first.units.Units.Meter;
import static edu.wpi.first.units.Units.Meters;
import static edu.wpi.first.units.Units.MetersPerSecond;
import static edu.wpi.first.units.Units.MetersPerSecondPerSecond;
import static edu.wpi.first.units.Units.RadiansPerSecond;
import static edu.wpi.first.units.Units.RadiansPerSecondPerSecond;
import static edu.wpi.first.units.Units.Seconds;

import edu.wpi.first.epilogue.Epilogue;
import edu.wpi.first.epilogue.Logged;
import edu.wpi.first.math.MathUtil;
import edu.wpi.first.math.controller.ElevatorFeedforward;
import edu.wpi.first.math.controller.ProfiledPIDController;
import edu.wpi.first.math.trajectory.TrapezoidProfile.Constraints;
import edu.wpi.first.networktables.DoubleEntry;
import edu.wpi.first.units.measure.Distance;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Elevator extends SubsystemBase implements AutoCloseable {
    private final ElevatorIO hardware;

    @Logged 
    private final ProfiledPIDController pid = new ProfiledPIDController(
        P,
        I,
        D,
        new Constraints(
                MAX_VELOCITY.in(MetersPerSecond),
                MAX_ACCEL.in(MetersPerSecondPerSecond)
            )
    );

    private final DoubleEntry tuningP = Tuning.entry("Robot/tuning/elevator/P", P);
    private final DoubleEntry tuningI = Tuning.entry("Robot/tuning/elevator/I", I);
    private final DoubleEntry tuningD = Tuning.entry("Robot/tuning/elevator/D", D);
    private final DoubleEntry tuningS = Tuning.entry("Robot/tuning/elevator/S", S);
    private final DoubleEntry tuningG = Tuning.entry("Robot/tuning/elevator/G", G);
    private final DoubleEntry tuningV = Tuning.entry("Robot/tuning/elevator/V", V);
    private final DoubleEntry tuningA = Tuning.entry("Robot/tuning/elevator/A", A);

    private final ElevatorFeedforward ff =
        new ElevatorFeedforward(S, G, V, A);

    public Elevator(ElevatorIO hardware) {
        setDefaultCommand(retract());
        this.hardware = hardware;

        pid.setTolerance(POSITION_TOLERANCE.in(Meters));
        pid.reset(hardware.getPosition());
        pid.setGoal(MIN_EXTENSION.in(Meters));
    }

    public static Elevator create() {
        return Robot.isReal() ? new Elevator(new RealElevator()) : new Elevator(new SimElevator());
    }

    public static Elevator none() {
        return new Elevator(new NoElevator());
    }

    public Command retract() {
        return goTo(MIN_EXTENSION.in(Meters)).withName("retracting");
    }

    public Command goTo(DoubleSupplier height) {
        return run(() -> update(height.getAsDouble())).finallyDo(() -> hardware.setVoltage(0));
    }

    public Command goTo(double height) {
        return goTo(() -> height);
    }

    private void update(double position) {
        double goal =
            Double.isNaN(position)
                ? MIN_EXTENSION.in(Meters)
                : MathUtil.clamp(position, MIN_EXTENSION.in(Meters), MAX_EXTENSION.in(Meters));
        
        double lastVelocity = pid.getSetpoint().velocity;
        double feedback = pid.calculate(hardware.getPosition(), goal);
        double feedforward = ff.calculateWithVelocities(lastVelocity, pid.getSetpoint().velocity);

        Epilogue.getConfig().backend.log("/Robot/elevator/elevator voltage", feedback + feedforward);
        hardware.setVoltage(feedforward + feedback);
    }

    public Command scoreLevel(Level level) {
        return goTo(level.extension.in(Meters)).withName("scoring");
    }

    public Command manualElevator(InputStream input) {
        return goTo(input
            .deadband(.15, 1)
            .scale(MAX_VELOCITY.in(MetersPerSecond))
            .scale(2)
            .scale(Constants.PERIOD.in(Seconds))
            .rateLimit(MAX_ACCEL.in(MetersPerSecondPerSecond))
            .add(() -> pid.getGoal().position))
            .withName("manual elevator");
    }

    @Logged 
    public double getPosition() {
        return hardware.getPosition();
    }

    @Logged
    public double getVelocity() {
        return hardware.getVelocity();
    }

    @Logged
    public boolean atGoal() {
        return pid.atGoal();
    }

    public boolean atPosition(double position) {
        return Math.abs(getPosition() - position)
            < POSITION_TOLERANCE.in(Meters);
    }   

    @Logged
    public double positionSetpoint() {
        return pid.getSetpoint().position;
    }

    @Logged
    public double velocitySetpoint() {
        return pid.getSetpoint().velocity;
    }

    @Override
    public void periodic() {
        if (Constants.TUNING) {
            pid.setPID(tuningP.get(), tuningI.get(), tuningD.get());

            ff.setKs(tuningS.get());
            ff.setKg(tuningG.get());
            ff.setKv(tuningV.get());
            ff.setKa(tuningA.get());
        }
    }

    public Command goToTest(Distance testHeight) {
        return goTo(testHeight.in(Meters))
            .until(this::atGoal)
            .withTimeout(5);
    }

    @Override
    public void close() throws Exception {
        hardware.close();
    }
}
