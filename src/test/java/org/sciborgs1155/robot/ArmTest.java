package org.sciborgs1155.robot;

import static edu.wpi.first.units.Units.Radians;
import static edu.wpi.first.units.Units.Seconds;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.sciborgs1155.lib.UnitTestingUtil.*;
import static org.sciborgs1155.robot.arm.ArmConstants.MAX_ANGLE;
import static org.sciborgs1155.robot.arm.ArmConstants.MIN_ANGLE;

import edu.wpi.first.units.measure.Angle;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.Test;
import org.sciborgs1155.robot.arm.Arm;

class ArmTest {
  Arm arm;

  private static final double TOLERANCE = 0.1;

  @BeforeEach
  void setup() {
    setupTests();
    arm = Arm.create();
  }

  @AfterEach
  void destroy() throws Exception {
    reset(arm);
  }

  @Test
  void fullExtension() {
    arm.goTo(MIN_ANGLE);
    fastForward(Seconds.of(5));
    assertEquals(arm.positionSetpoint(), arm.position(), TOLERANCE);

    arm.goTo(MAX_ANGLE);
    fastForward(Seconds.of(5));
    assertEquals(arm.positionSetpoint(), arm.position(), TOLERANCE);
  }

  @RepeatedTest(5)
  void randExtension() {
    Angle randomAngle =
        Radians.of(Math.random() * MAX_ANGLE.minus(MIN_ANGLE).in(Radians) + MIN_ANGLE.in(Radians));
    arm.goTo(randomAngle);

    fastForward(Seconds.of(5));
    assertEquals(arm.positionSetpoint(), arm.position(), TOLERANCE);
  }
}
