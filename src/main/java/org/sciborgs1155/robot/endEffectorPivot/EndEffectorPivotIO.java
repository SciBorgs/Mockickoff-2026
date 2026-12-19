package org.sciborgs1155.robot.endEffectorPivot;

import edu.wpi.first.units.measure.Angle;
import edu.wpi.first.units.measure.AngularVelocity;

public interface EndEffectorPivotIO extends AutoCloseable {

  /**
   * @param voltage Voltage
   */
  void setVoltage(double voltage);

  /**
   * @return position in raidnas
   */
  Angle position();

  /**
   * @return velocity in radians per sec
   */
  AngularVelocity velocity();

  /** Resets position */
  void resetPosition();
}
