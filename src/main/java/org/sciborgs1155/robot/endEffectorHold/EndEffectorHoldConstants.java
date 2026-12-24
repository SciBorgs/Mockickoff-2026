package org.sciborgs1155.robot.endeffectorhold;

import static edu.wpi.first.units.Units.Amps;

import edu.wpi.first.units.measure.Current;

public final class EndEffectorHoldConstants {
  public static final Current CURRENT_LIMIT = Amps.of(30); // seems like decent val
  public static final double GEARING = 2;
  public static final double END_EFFECTOR_GRAB_POWER = 0.85;
  public static final double END_EFFECTOR_HOLD_POWER = 0.05;

  private EndEffectorHoldConstants() {}
}
