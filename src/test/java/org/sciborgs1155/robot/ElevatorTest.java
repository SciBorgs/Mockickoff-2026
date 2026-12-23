package org.sciborgs1155.robot;

import static edu.wpi.first.units.Units.Meters;
import static edu.wpi.first.units.Units.Seconds;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.sciborgs1155.lib.UnitTestingUtil.*;
import static org.sciborgs1155.robot.elevator.ElevatorConstants.POSITION_TOLERANCE;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;
import org.sciborgs1155.lib.UnitTestingUtil;
import org.sciborgs1155.robot.elevator.Elevator;
import org.sciborgs1155.robot.elevator.SimElevator;
import org.sciborgs1155.robot.elevator.ElevatorConstants.Level;

import edu.wpi.first.wpilibj2.command.CommandScheduler;

public class ElevatorTest {
    private Elevator elevator;

    @BeforeEach
    void setup() {
        setupTests();
        elevator = new Elevator(new SimElevator());
    }

    @AfterEach
    void cleanup() throws Exception {
        reset(elevator);
    }

    @ParameterizedTest
    @EnumSource(Level.class)
    void atScoringHeightAfterFiveSeconds(Level level) {
        CommandScheduler.getInstance()
            .schedule(elevator.scoreLevel(level));

        fastForward(Seconds.of(5));

        assertEquals(
            level.extension.in(Meters),
            elevator.getPosition(),
            POSITION_TOLERANCE.in(Meters)
        );

        assertTrue(elevator.atGoal());
    }
}

