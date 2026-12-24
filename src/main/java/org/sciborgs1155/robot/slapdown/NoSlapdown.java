package org.sciborgs1155.robot.slapdown;

import static edu.wpi.first.units.Units.*;

import edu.wpi.first.units.measure.Angle;
import edu.wpi.first.units.measure.AngularVelocity;

public class NoSlapdown implements SlapdownIO {

  /**
   * @return construct NoSlapdown, which effectively only works as a placeholder
   */
  public NoSlapdown() {}

  @Override
  public void setVoltage(double voltage) {}

  @Override
  public boolean atPosition(double position) {
    return false;
  }

  @Override
  public Angle getPosition() {
    return Radians.of(0.0);
  }

  @Override
  public AngularVelocity getVelocity() {
    return RadiansPerSecond.of(0.0);
  }

  @Override
  public void close() {}
}
