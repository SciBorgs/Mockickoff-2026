package org.sciborgs1155.robot.elevator;

import static edu.wpi.first.units.Units.Amps;
import static edu.wpi.first.units.Units.Meters;
import static edu.wpi.first.units.Units.Pounds;
import static edu.wpi.first.units.Units.RadiansPerSecond;
import static edu.wpi.first.units.Units.RadiansPerSecondPerSecond;

import edu.wpi.first.units.measure.AngularAcceleration;
import edu.wpi.first.units.measure.AngularVelocity;
import edu.wpi.first.units.measure.Current;
import edu.wpi.first.units.measure.Mass;

public class ElevatorConstants {
    public static final double P = 0.1; // Placeholder value, replace with actual P 
    public static final double I = 0.0; // Placeholder value, replace with actual I 
    public static final double D = 0.0; // Placeholder value, replace with actual D 

    public static final double S = 0.5; // Placeholder value, replace with actual S
    public static final double V = 1.0; // Placeholder value, replace with actual
    public static final double G = 0.0; // Placeholder value, replace with actual G
    public static final double A = 0.1; // Placeholder value, replace with actual A

    public static final Mass WEIGHT = Pounds.of(6.142);

    public static final AngularAcceleration MAX_ACCEL = RadiansPerSecondPerSecond.of(12);
    public static final AngularVelocity MAX_VELOCITY = RadiansPerSecond.of(8);

    public static final double CONVERSION_FACTOR = 1.0; // Placeholder value, replace with actual conversion factor
    public static final Current CURRENT_LIMIT = Amps.of(40.0); // Placeholder value, replace with

    public enum Level {
    }
    
    private ElevatorConstants() {}
}