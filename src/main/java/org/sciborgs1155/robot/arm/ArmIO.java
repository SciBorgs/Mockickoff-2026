package org.sciborgs1155.robot.arm;

/** Hardware interface for {@link Arm} subsystem */
public interface ArmIO extends AutoCloseable {
  /**
   * @return The position in radians.
   */
  double position();

  /**
   * @return The position in radians/sec.
   */
  double velocity();

  /** Sets the voltage of the arm motor. */
  void setVoltage(double voltage);

  /**
   * (non-Javadoc)
   *
   * @see java.lang.AutoCloseable#close()
   */
  @Override
  void close();
}
