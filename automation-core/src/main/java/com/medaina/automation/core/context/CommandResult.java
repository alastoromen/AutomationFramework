package com.medaina.automation.core.context;

import java.time.Instant;
import java.util.Objects;

public final class CommandResult {

    private final String commandName;
    private final CommandStatus status;
    private final Instant startTime;
    private final Instant endTime;
    private final Throwable failure;

    public CommandResult(
            String commandName,
            CommandStatus status,
            Instant startTime,
            Instant endTime,
            Throwable failure) {

        this.commandName = Objects.requireNonNull(commandName);
        this.status = Objects.requireNonNull(status);
        this.startTime = Objects.requireNonNull(startTime);
        this.endTime = Objects.requireNonNull(endTime);
        this.failure = failure;
        if (status == CommandStatus.FAILED && failure == null) {
            throw new IllegalArgumentException("Failed commands must include a failure");
        }

        if (status == CommandStatus.PASSED && failure != null) {
            throw new IllegalArgumentException("Passed commands cannot include a failure");
        }
        if (endTime.isBefore(startTime)) {
            throw new IllegalArgumentException("End time cannot be before start time");
        }
    }

    public String getCommandName() {
        return commandName;
    }

    public CommandStatus getStatus() {
        return status;
    }

    public Instant getStartTime() {
        return startTime;
    }

    public Instant getEndTime() {
        return endTime;
    }

    public Throwable getFailure() {
        return failure;
    }
}