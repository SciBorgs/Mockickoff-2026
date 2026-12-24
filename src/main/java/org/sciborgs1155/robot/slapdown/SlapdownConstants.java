package org.sciborgs1155.robot.slapdown;

import static edu.wpi.first.units.Units.*;

import edu.wpi.first.math.trajectory.TrapezoidProfile;
import edu.wpi.first.units.VoltageUnit;
import edu.wpi.first.units.measure.Angle;
import edu.wpi.first.units.measure.AngularAcceleration;
import edu.wpi.first.units.measure.AngularVelocity;
import edu.wpi.first.units.measure.Current;
import edu.wpi.first.units.measure.Distance;
import edu.wpi.first.units.measure.Time;
import edu.wpi.first.units.measure.Velocity;
import edu.wpi.first.units.measure.Voltage;

public final class SlapdownConstants {
  // Hey you! As of 12/23, these constants were copied from rookie bot except for
  // PID SVGA.
  // (Modified same day as writing this)
  // Replace later!
  // David says hi
  // Jacob said hi to david

  public static final Current CURRENT_LIMIT = Amps.of(30);

  public static final double INTAKE_POWER = 0.85;
  public static final double GEARING = 2;
  public static final double MOI = 0.0045821517; // made by david pls fix later
  public static final Distance INTAKE_RADIUS = Meters.of(5); // made by david pls fix later
  public static final Angle MIN_ANGLE = Degrees.of(0); // made by david pls fix later

  public static final Angle MAX_ANGLE = Degrees.of(90); // made by david pls fix later
  public static final Angle START_ANGLE = MAX_ANGLE; // made by david pls fix later
  public static final Angle STARTING_ANGLE = Degrees.of(0); // made by david pls fix later
  public static final Current STATOR_LIMIT = Amps.of(1); // made by david pls fix later
  public static final Angle POSITION_TOLERANCE = Radians.of(0.05);

  public static final double P = 2;
  public static final double I = 0;
  public static final double D = 0.0f;

  public static final double S = 0;
  public static final double V = 0;
  public static final double G = 0.015;
  public static final double A = 0;

  public static final Velocity<VoltageUnit> RAMP_RATE = Volts.of(0.5).per(Second);
  public static final Voltage STEP_VOLTAGE = Volts.of(0.3);
  public static final Time TIME_OUT = Seconds.of(1);

  public static final AngularVelocity MAX_VELOCITY = RadiansPerSecond.of(5);
  public static final AngularAcceleration MAX_ACCELERATION = RadiansPerSecondPerSecond.of(7);
  public static final TrapezoidProfile.Constraints CONSTRAINTS =
      new TrapezoidProfile.Constraints(
          MAX_VELOCITY.in(RadiansPerSecond), MAX_ACCELERATION.in(RadiansPerSecondPerSecond));

  private SlapdownConstants() {}
}
