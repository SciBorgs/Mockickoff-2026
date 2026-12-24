package org.sciborgs1155.robot.endeffectorpivot;

import static edu.wpi.first.units.Units.Amps;
import static edu.wpi.first.units.Units.Degrees;
import static edu.wpi.first.units.Units.Inches;
import static edu.wpi.first.units.Units.Radians;
import static edu.wpi.first.units.Units.RadiansPerSecond;
import static edu.wpi.first.units.Units.RadiansPerSecondPerSecond;

import edu.wpi.first.units.measure.Angle;
import edu.wpi.first.units.measure.AngularAcceleration;
import edu.wpi.first.units.measure.AngularVelocity;
import edu.wpi.first.units.measure.Current;
import edu.wpi.first.units.measure.Distance;

public final class EndEffectorPivotConstants {

  /** Change all */
  public static final Current STATOR_LIMIT = Amps.of(30); // check

  public static final Current SUPPLY_LIMIT = Amps.of(30); // check
  public static final double GEARING = 25.0 * 2.5;
  public static final double MOI = 0.2135396026;
  public static final Angle MIN_ANGLE = Radians.of(0);
  public static final Angle MAX_ANGLE = Degrees.of(120);
  public static final Distance LENGTH = Inches.of(18.5);

  public static final double P = 10.0;
  public static final double I = 0;
  public static final double D = 0;

  public static final double S = 0;
  public static final double V = 0.76;
  public static final double G = 0.32;
  public static final double A = 0;

  public static final Angle POSITION_TOLERANCE = Radians.of(0.1);

  public static final AngularAcceleration MAX_ACCEL = RadiansPerSecondPerSecond.of(12);
  public static final AngularVelocity MAX_VELOCITY = RadiansPerSecond.of(8);

  private EndEffectorPivotConstants() {}
}
