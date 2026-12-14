package org.sciborgs1155.robot.elevator;

import static edu.wpi.first.units.Units.Amps;
import static edu.wpi.first.units.Units.Meters;

import edu.wpi.first.units.measure.Current;

public class ElevatorConstants implements ElevatorIO {
    public static final double CONVERSION_FACTOR = 1.0; // Placeholder value, replace with actual conversion factor
    public static final Current CURRENT_LIMIT = Amps.of(40.0); // Placeholder value, replace with

    public enum Level {
    }

    @Override
    public void close() throws Exception {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'close'");
    }

    @Override
    public void setVoltage(double voltage) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'setVoltage'");
    }

    @Override
    public double getPosition() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getPosition'");
    }

    @Override
    public double velocity() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'velocity'");
    }

    @Override
    public void reset() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'reset'");
    }
    
}