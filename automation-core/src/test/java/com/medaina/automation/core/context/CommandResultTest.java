package com.medaina.automation.core.context;

import org.junit.jupiter.api.Test;

import java.time.Instant;

import static org.junit.jupiter.api.Assertions.assertThrows;

class CommandResultTest {

    @Test
    void shouldRejectFailedResultWithoutFailureCause() {
        Instant now = Instant.now();

        assertThrows(IllegalArgumentException.class, () ->
                new CommandResult(
                        "Wait",
                        CommandStatus.FAILED,
                        now,
                        now,
                        null
                )
        );
    }
    @Test
    void shouldRejectPassedResultWithFailureCause() {
        Instant now = Instant.now();

        assertThrows(IllegalArgumentException.class, () ->
                new CommandResult(
                        "Wait",
                        CommandStatus.PASSED,
                        now,
                        now,
                        new RuntimeException("Unexpected failure")
                )
        );
    }
    @Test
    void shouldRejectEndTimeBeforeStartTime() {
        Instant startTime = Instant.now();
        Instant endTime = startTime.minusSeconds(1);

        assertThrows(IllegalArgumentException.class, () ->
                new CommandResult(
                        "Wait",
                        CommandStatus.PASSED,
                        startTime,
                        endTime,
                        null
                )
        );
    }
}