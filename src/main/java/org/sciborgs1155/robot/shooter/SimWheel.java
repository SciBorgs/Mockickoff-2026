package org.sciborgs1155.robot.shooter;

import static edu.wpi.first.units.Units.Seconds;
import static org.sciborgs1155.robot.Constants.PERIOD;
import static org.sciborgs1155.robot.shooter.ShooterConstants.*;


import edu.wpi.first.math.system.plant.DCMotor;
import edu.wpi.first.math.system.plant.LinearSystemId;
import edu.wpi.first.wpilibj.simulation.FlywheelSim;

public class SimWheel implements WheelIO{

    private final FlywheelSim flywheelSim;

    public SimWheel(){
        flywheelSim = new FlywheelSim(
            LinearSystemId.createFlywheelSystem(DCMotor.getKrakenX60(2), MOI, GEARING),
            DCMotor.getKrakenX60(2));
    }

    @Override
    public void close() throws Exception {}

    @Override
    public void setVoltage(double voltage) {
        flywheelSim.setInputVoltage(voltage);
        flywheelSim.update(PERIOD.in(Seconds));
    }

    @Override
    public double velocity() {
        return flywheelSim.getAngularVelocityRadPerSec();
    }
    
}
