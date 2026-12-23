package org.sciborgs1155.robot.endeffectorpivot;

import static edu.wpi.first.units.Units.Radians;
import static edu.wpi.first.units.Units.RadiansPerSecond;

import edu.wpi.first.units.measure.Angle;
import edu.wpi.first.units.measure.AngularVelocity;

public class NoEndEffectorPivot implements EndEffectorPivotIO {

  @Override
  public void close() throws Exception {}

  @Override
  public void setVoltage(double voltage) {}

  @Override
  public Angle position() {
    return Radians.of(0);
  }

  @Override
  public AngularVelocity velocity() {
    return RadiansPerSecond.of(0);
  }

  @Override
  public void resetPosition() {}
}
