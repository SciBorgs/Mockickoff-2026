package org.sciborgs1155.robot.shooter;

public interface WheelIO extends AutoCloseable {

  /**
   * sets voltage of fly wheel
   *
   * @param voltage
   */
  void setVoltage(double voltage);

  /**
   * returns velocity of flywheel in rads per second
   *
   * @return velocity in rads / sec
   */
  double velocity();
}
