package org.sciborgs1155.robot.slapdown;

import static edu.wpi.first.units.Units.*;
import static org.sciborgs1155.robot.slapdown.SlapdownConstants.*;

import edu.wpi.first.math.system.plant.DCMotor;
import edu.wpi.first.units.measure.Angle;
import edu.wpi.first.units.measure.AngularVelocity;
import edu.wpi.first.wpilibj.simulation.SingleJointedArmSim;

public class SimSlapdown implements SlapdownIO {

  private final SingleJointedArmSim sim =
      new SingleJointedArmSim(
          DCMotor.getKrakenX44(1),
          GEARING,
          MOI,
          INTAKE_RADIUS.in(Meters),
          MIN_ANGLE.in(Radians),
          MAX_ANGLE.in(Radians),
          true,
          STARTING_ANGLE.in(Radians));

  /**
   * sets voltage of intake
   *
   * @param voltage
   */
  @Override
  public void setVoltage(double voltage) {
    sim.setInputVoltage(voltage);
  }

  @Override
  public boolean atPosition(double target) {
    return Math.abs(sim.getAngleRads() - target) <= POSITION_TOLERANCE.in(Radians);
  }

  /**
   * @return position of intake in radians
   *     <p>params: none
   */
  @Override
  public Angle getPosition() {
    return Radians.of(sim.getAngleRads());
  }

  /**
   * @return intake velocity in radians per second
   *     <p>params: none
   */
  @Override
  public AngularVelocity getVelocity() {
    return RadiansPerSecond.of(sim.getVelocityRadPerSec());
  }

  /** sets sim slapdown to stop (0.0 volts) */
  public void stop() {
    sim.setState(STARTING_ANGLE.in(Radians), 0);
  }

  @Override
  public void periodic() {
    sim.update(0.02);
  }

  @Override
  public void close() {}
}
