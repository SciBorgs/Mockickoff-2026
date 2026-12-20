package org.sciborgs1155.robot.shooter;

import org.sciborgs1155.lib.FaultLogger;
import org.sciborgs1155.lib.TalonUtils;

import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.controls.Follower;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.MotorAlignmentValue;
import com.ctre.phoenix6.signals.NeutralModeValue;


import static org.sciborgs1155.robot.Ports.Shooter.*;
import static org.sciborgs1155.robot.shooter.ShooterConstants.*;
import static edu.wpi.first.units.Units.Amps;
import static edu.wpi.first.units.Units.RadiansPerSecond;
import static org.sciborgs1155.robot.Constants.*;

public class RealWheel implements WheelIO{

    private final TalonFX leader;
    private final TalonFX follower;
    private final TalonFXConfiguration config;


    public RealWheel(){
        leader = new TalonFX(LEADER, SHOOTING_CANIVORE);
        follower = new TalonFX(FOLLOWER, SHOOTING_CANIVORE);

        config = new TalonFXConfiguration();

        config.CurrentLimits.StatorCurrentLimit = STATOR_CURRENT_LIMIT.in(Amps);
        config.CurrentLimits.SupplyCurrentLimit = SUPPLY_CURRENT_LIMIT.in(Amps);
        
        config.Feedback.SensorToMechanismRatio = GEARING;
        
        config.MotorOutput.NeutralMode = NeutralModeValue.Coast;

        follower.setControl(new Follower(LEADER, MotorAlignmentValue.Aligned));

        leader.getConfigurator().apply(config);
        follower.getConfigurator().apply(config);

        FaultLogger.register(leader);
        FaultLogger.register(follower);

        TalonUtils.addMotor(leader);
        TalonUtils.addMotor(follower);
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
    public double velocity() {
        return leader.getVelocity().getValue().in(RadiansPerSecond);
    }
    
}
