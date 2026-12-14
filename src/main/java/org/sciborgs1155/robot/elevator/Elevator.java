package org.sciborgs1155.robot.elevator;

import org.sciborgs1155.robot.Robot;

import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Elevator extends SubsystemBase implements AutoCloseable {
    private final ElevatorIO hardware;

    public Elevator(ElevatorIO hardware) {
        this.hardware = hardware;
    }

    public Elevator create() {
        return Robot.isReal() ? new Elevator(new RealElevator()) : new Elevator(new SimElevator());
    }

    public Elevator none() {
        return new Elevator(new NoElevator());
    }

    @Override 
    public void close() throws Exception {

    }
}
