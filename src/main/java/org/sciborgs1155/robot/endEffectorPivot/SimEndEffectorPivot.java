package org.sciborgs1155.robot.endeffectorpivot;

import static edu.wpi.first.units.Units.Meters;
import static edu.wpi.first.units.Units.Radians;
import static edu.wpi.first.units.Units.RadiansPerSecond;
import static edu.wpi.first.units.Units.Seconds;
import static org.sciborgs1155.robot.Constants.PERIOD;
import static org.sciborgs1155.robot.endeffectorpivot.EndEffectorPivotConstants.GEARING;
import static org.sciborgs1155.robot.endeffectorpivot.EndEffectorPivotConstants.LENGTH;
import static org.sciborgs1155.robot.endeffectorpivot.EndEffectorPivotConstants.MAX_ANGLE;
import static org.sciborgs1155.robot.endeffectorpivot.EndEffectorPivotConstants.MIN_ANGLE;
import static org.sciborgs1155.robot.endeffectorpivot.EndEffectorPivotConstants.MOI;

import edu.wpi.first.math.system.plant.DCMotor;
import edu.wpi.first.units.measure.Angle;
import edu.wpi.first.units.measure.AngularVelocity;
import edu.wpi.first.wpilibj.simulation.SingleJointedArmSim;

public class SimEndEffectorPivot implements EndEffectorPivotIO {
  private final SingleJointedArmSim sim;

  /** Creates a sim arm */
  public SimEndEffectorPivot() {
    sim =
        new SingleJointedArmSim(
            DCMotor.getKrakenX44(1),
            GEARING,
            MOI,
            LENGTH.in(Meters),
            MIN_ANGLE.in(Radians),
            MAX_ANGLE.in(Radians),
            true,
            0);
  }

  @Override
  public void close() throws Exception {}

  @Override
  public void setVoltage(double voltage) {
    sim.setInputVoltage(voltage);
    sim.update(PERIOD.in(Seconds));
  }

  @Override
  public Angle position() {
    return Radians.of(sim.getAngleRads());
  }

  @Override
  public AngularVelocity velocity() {
    return RadiansPerSecond.of(sim.getVelocityRadPerSec());
  }

  @Override
  public void resetPosition() {
    sim.setState(0, 0);
  }
}
