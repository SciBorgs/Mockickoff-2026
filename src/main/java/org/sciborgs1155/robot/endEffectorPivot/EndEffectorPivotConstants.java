package org.sciborgs1155.robot.endEffectorPivot;

import static edu.wpi.first.units.Units.Amps;
import static edu.wpi.first.units.Units.Inches;
import static edu.wpi.first.units.Units.MetersPerSecond;
import static edu.wpi.first.units.Units.Radians;
import static edu.wpi.first.units.Units.RadiansPerSecond;

import edu.wpi.first.units.measure.Angle;
import edu.wpi.first.units.measure.AngularVelocity;
import edu.wpi.first.units.measure.Current;
import edu.wpi.first.units.measure.Distance;
import edu.wpi.first.units.measure.LinearVelocity;

public class EndEffectorPivotConstants {
  public static final Current STATOR_LIMIT = Amps.of(30); // check
  public static final Current SUPPLY_LIMIT = Amps.of(30); // check
  public static final double GEARING = 50.0;
  public static final double MOI = 0.200;
  public static final Angle MIN_ANGLE = Radians.of(0);
  public static final Angle MAX_ANGLE = Radians.of(2 * Math.PI);
  public static final Distance LENGTH = Inches.of(20); //

  public static final double P = 5.0;
  public static final double I = 0;
  public static final double D = 0.1;

  public static final double S = 0.3;
  public static final double V = 0.2;
  public static final double G = 0.9;
  public static final double A = 0.6;

  public static final Angle POSITION_TOLERANCE = Radians.of(0.1);

  public static final AngularVelocity MAX_ACCEL = RadiansPerSecond.of(.2);
  public static final LinearVelocity MAX_VELOCTIY = MetersPerSecond.of(25);
}
