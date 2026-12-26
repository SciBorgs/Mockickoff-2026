package org.sciborgs1155.robot;

import static edu.wpi.first.units.Units.RadiansPerSecond;
import static edu.wpi.first.units.Units.Seconds;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.sciborgs1155.lib.UnitTestingUtil.*;
import static org.sciborgs1155.robot.shooter.ShooterConstants.MAX_VELOCITY;
import static org.sciborgs1155.robot.shooter.ShooterConstants.VELOCITY_TOLERANCE;

import edu.wpi.first.wpilibj2.command.CommandScheduler;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.RepeatedTest;
import org.sciborgs1155.robot.shooter.Shooter;

public class ShooterTest {
  private Shooter shooter;

  /** sets up test */
  @BeforeEach
  public void setup() {
    setupTests();
    shooter = Shooter.create();
  }

  /**
   * destroys test
   *
   * @throws Exception
   */
  @AfterEach
  public void destroy() throws Exception {
    reset(shooter);
  }

  /**
   * tests random velocities for shooter wheel
   *
   * @throws Exception
   */
  @RepeatedTest(5)
  public void randVelocity() throws Exception {
    double val = Math.random();
    double setpoint = val * MAX_VELOCITY.in(RadiansPerSecond);
    CommandScheduler.getInstance().schedule(shooter.runShooter(() -> setpoint));
    fastForward(Seconds.of(5));
    assertEquals(shooter.velocity(), setpoint, VELOCITY_TOLERANCE.in(RadiansPerSecond));
  }
}
