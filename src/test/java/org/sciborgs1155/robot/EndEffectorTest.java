package org.sciborgs1155.robot;

import static edu.wpi.first.units.Units.Radians;
import static edu.wpi.first.units.Units.Seconds;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.sciborgs1155.lib.UnitTestingUtil.fastForward;
import static org.sciborgs1155.lib.UnitTestingUtil.reset;
import static org.sciborgs1155.lib.UnitTestingUtil.setupTests;
import static org.sciborgs1155.robot.endEffectorPivot.EndEffectorPivotConstants.MAX_ANGLE;
import static org.sciborgs1155.robot.endEffectorPivot.EndEffectorPivotConstants.MIN_ANGLE;
import static org.sciborgs1155.robot.endEffectorPivot.EndEffectorPivotConstants.POSITION_TOLERANCE;

import edu.wpi.first.math.MathUtil;
import edu.wpi.first.wpilibj2.command.CommandScheduler;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.RepeatedTest;
import org.sciborgs1155.robot.endEffectorPivot.EndEffectorPivot;

public class EndEffectorTest {
  private EndEffectorPivot endEffectorPivot;

  @BeforeEach
  public void intitalize() {
    setupTests();
    endEffectorPivot = EndEffectorPivot.create();
  }

  @AfterEach
  public void destroy() throws Exception {
    reset(endEffectorPivot);
  }

  @RepeatedTest(5)
  public void orientation() {
    double val = Math.random();

    double target =
        MathUtil.clamp(val * MAX_ANGLE.in(Radians), MIN_ANGLE.in(Radians), MAX_ANGLE.in(Radians));
    CommandScheduler.getInstance().schedule((endEffectorPivot.goTo(() -> target)));
    fastForward(Seconds.of(3));
    assertEquals(target, endEffectorPivot.position(), POSITION_TOLERANCE.in(Radians));
  }
}
