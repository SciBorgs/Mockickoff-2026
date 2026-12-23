package org.sciborgs1155.robot.slapdown;

import edu.wpi.first.units.measure.Angle;
import edu.wpi.first.units.measure.AngularVelocity;

public interface SlapdownIO extends AutoCloseable {

  /**
   * @param voltage the voltage to set the intake motor to.
   */
  void setVoltage(double voltage);

  /**
   * @return returns the position of the intake in radians.
   */
  Angle getPosition();

  /**
   * @return returns the velocity of the intake in radians per second.
   */
  AngularVelocity getVelocity();

  /**
   * @return returns a bool on whether the motor position is close enough to the target.
   * @param target
   */
  boolean atPosition(double target);

  // stop method is redundant

  // void stop();

  default void periodic() {}

  /**
   * @return meant to ensure memory is freed up correctly between runs.
   */
  @Override
  void close();
}
