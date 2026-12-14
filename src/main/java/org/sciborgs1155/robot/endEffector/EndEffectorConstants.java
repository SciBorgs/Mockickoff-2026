package org.sciborgs1155.robot.endEffector;

import static edu.wpi.first.units.Units.Amps;

import edu.wpi.first.units.measure.Current;

public class EndEffectorConstants {
  public static final Current CURRENT_LIMIT = Amps.of(30); // seems like decent val
  public static final double GEARING = 2;
}
