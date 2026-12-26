package org.sciborgs1155.robot;

import static edu.wpi.first.units.Units.Radians;
import static edu.wpi.first.units.Units.Seconds;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.sciborgs1155.lib.UnitTestingUtil.fastForward;
import static org.sciborgs1155.lib.UnitTestingUtil.reset;
import static org.sciborgs1155.robot.slapdown.SlapdownConstants.*;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.CommandScheduler;
import java.util.Set;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.RepeatedTest;
import org.sciborgs1155.lib.Assertion;
import org.sciborgs1155.lib.Assertion.EqualityAssertion;
import org.sciborgs1155.lib.Test;
import org.sciborgs1155.robot.slapdown.Slapdown;

class SlapdownTest {
  Slapdown slapdown;

  /** sets up slapdown */
  @BeforeEach
  void setup() {
    slapdown = Slapdown.create();
  }

  /** uses lambda command to pass test */
  Test goToTest(double angle) {
    Command testCommand = slapdown.goTo(angle);
    EqualityAssertion atGoal =
        Assertion.eAssert(
            "Slapdown angle",
            () -> angle,
            () -> slapdown.position().in(Radians),
            POSITION_TOLERANCE.in(Radians));

    return new Test(testCommand, Set.of(atGoal));
  }

  /**
   * @throws Exception reset pos
   */
  @AfterEach
  void destroy() throws Exception {
    reset(slapdown);
  }

  /** tests if changing orientation works correctly */
  @RepeatedTest(5)
  void orientation() {
    double val = Math.random();
    double setpoint = val * MAX_ANGLE.in(Radians);
    CommandScheduler.getInstance().schedule(slapdown.goTo(setpoint));
    fastForward(Seconds.of(5));
    assertEquals(setpoint, slapdown.position().in(Radians), POSITION_TOLERANCE.in(Radians));
  }
}
