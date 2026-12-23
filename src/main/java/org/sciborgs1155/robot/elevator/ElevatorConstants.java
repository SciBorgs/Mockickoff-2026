package org.sciborgs1155.robot.elevator;

import static edu.wpi.first.units.Units.Amps;
import static edu.wpi.first.units.Units.Centimeters;
import static edu.wpi.first.units.Units.Inches;
import static edu.wpi.first.units.Units.Meters;
import static edu.wpi.first.units.Units.MetersPerSecond;
import static edu.wpi.first.units.Units.MetersPerSecondPerSecond;
import static edu.wpi.first.units.Units.Pounds;
import static edu.wpi.first.units.Units.RadiansPerSecond;
import static edu.wpi.first.units.Units.RadiansPerSecondPerSecond;

import edu.wpi.first.units.measure.AngularAcceleration;
import edu.wpi.first.units.measure.AngularVelocity;
import edu.wpi.first.units.measure.Current;
import edu.wpi.first.units.measure.Distance;
import edu.wpi.first.units.measure.LinearAcceleration;
import edu.wpi.first.units.measure.LinearVelocity;
import edu.wpi.first.units.measure.Mass;

public class ElevatorConstants {
    public static final double P = 3; // Placeholder value, replace with actual P 
    public static final double I = 0.0; // Placeholder value, replace with actual I 
    public static final double D = 0.0; // Placeholder value, replace with actual D 

    public static final double S = 0.0755; // Placeholder value, replace with actual S
    public static final double V = 3.7; // Placeholder value, replace with actual V
    public static final double G = 0.2645; // Placeholder value, replace with actual G
    public static final double A = 0.012; // Placeholder value, replace with actual A

    public static final Mass WEIGHT = Pounds.of(6.142);
    public static final double GEARING = 10.0; // Placeholder value, replace with actual gearing
    public static final Distance SPROCKET_RADIUS = Inches.of(1.7565 / 2); // Placeholder value, replace with actual sprocket radius

    public static final LinearVelocity MAX_VELOCITY = MetersPerSecond.of(2);
    public static final LinearAcceleration MAX_ACCEL = MetersPerSecondPerSecond.of(2.8);

    public static final Distance MIN_EXTENSION = Meters.of(0.0); // Placeholder value, replace with actual minimum extension
    public static final Distance MAX_EXTENSION = Meters.of(1.455); // Placeholder value, replace with actual maximum extension

    public static final Distance POSITION_TOLERANCE = Centimeters.of(3.5); // (1.0);
    public static final double VELOCITY_TOLERANCE = 0.005; // (0.1);

    public static final double CONVERSION_FACTOR = 1.0; // Placeholder value, replace with actual conversion factor
    public static final Current CURRENT_LIMIT = Amps.of(40.0); // Placeholder value, replace with

    public enum Level {
        L1(Meters.of(0.3)),
        L2(Meters.of(0.488)),
        L3(Meters.of(0.838)),
        L4(Meters.of(1.408));

        public final Distance extension;

        Level(Distance extension) {
            this.extension = extension;
        }
    }
    
    private ElevatorConstants() {}
}