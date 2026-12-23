package org.sciborgs1155.robot.elevator;

import static edu.wpi.first.units.Units.Amps;

import org.sciborgs1155.lib.FaultLogger;
import org.sciborgs1155.lib.TalonUtils;
import org.sciborgs1155.robot.Ports;
import org.sciborgs1155.robot.elevator.ElevatorConstants.*;

import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.controls.Follower;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.NeutralModeValue;

public class RealElevator implements ElevatorIO {
    private final TalonFX leader = new TalonFX(Ports.Elevator.FRONT_LEADER);
    private final TalonFX follower = new TalonFX(Ports.Elevator.BACK_FOLLOWER);

    public RealElevator() {
        TalonFXConfiguration talonConfig = new TalonFXConfiguration();

        //follower.setControl(new Follower(Ports.Elevator.FRONT_LEADER, true));

        talonConfig.MotorOutput.NeutralMode = NeutralModeValue.Brake;
        talonConfig.Feedback.SensorToMechanismRatio = ElevatorConstants.CONVERSION_FACTOR;
        talonConfig.CurrentLimits.SupplyCurrentLimit = ElevatorConstants.CURRENT_LIMIT.in(Amps);

        leader.getConfigurator().apply(talonConfig);
        follower.getConfigurator().apply(talonConfig);

        leader.setPosition(0);
        follower.setPosition(0);

        TalonUtils.addMotor(leader);
        TalonUtils.addMotor(follower);
        
        FaultLogger.register(leader);
        FaultLogger.register(follower);
    }

    @Override
    public void close() throws Exception {
        leader.close();
        follower.close();
    }

    @Override
    public void setVoltage(double voltage) {
        leader.setVoltage(voltage);
    }

    @Override
    public double getPosition() {
        return leader.getPosition().getValueAsDouble();
    }

    @Override
    public double getVelocity() {
       return leader.getVelocity().getValueAsDouble();
    }

    @Override
    public void reset() {
        leader.setPosition(0);
    }
}
