package org.sciborgs1155.robot.slapdown;

import static edu.wpi.first.units.Units.*;

import edu.wpi.first.units.measure.Angle;
import edu.wpi.first.units.measure.AngularVelocity;

public class NoSlapdown implements SlapdownIO {
  // Sets voltage of intake
  public NoSlapdown() {
    return;
  }

  public void setVoltage(double voltage) {
    return;
  }

  public boolean atPosition(double position) {
    return false;
  }

  // Returns position of intake in radians
  public Angle getPosition() {
    return Radians.of(0.0);
  }

  // Returns velocity of intake in radians per second
  public AngularVelocity getVelocity() {
    return RadiansPerSecond.of(0.0);
  }

  // Stops motor (does nothing here)
  public void stop() {
    return;
  }

  // Dies
  public void close() {
  }
}
