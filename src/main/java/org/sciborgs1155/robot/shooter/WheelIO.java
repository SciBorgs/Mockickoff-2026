package org.sciborgs1155.robot.shooter;

public interface WheelIO extends AutoCloseable{
    
    void setVoltage(double voltage);
    
    double velocity();
}
