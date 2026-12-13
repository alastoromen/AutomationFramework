
package com.medaina.automation.core.context;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class ExecutionContext {


    private final String executionId;
    private Instant startTime;
    private Instant endTime;
    private ExecutionStatus status;
    private Throwable failure;
    private final List<CommandResult> commandResults = new ArrayList<>();

    public ExecutionContext() {
        this.executionId = UUID.randomUUID().toString();

        this.status = ExecutionStatus.CREATED;
    }

    public void start() {
        if (status != ExecutionStatus.INITIALIZING) {
            throw new IllegalStateException("Execution must be initialized before starting");
        }
        this.startTime = Instant.now();
        this.status = ExecutionStatus.RUNNING;
    }

    public void complete() {
        if (status != ExecutionStatus.RUNNING) {
            throw new IllegalStateException("Only running executions can be completed");
        }
        this.status = ExecutionStatus.COMPLETED;
        this.endTime = Instant.now();
    }

    public void fail(Throwable failure) {
        Objects.requireNonNull(failure, "Failure cannot be null");
        if (status == ExecutionStatus.COMPLETED ||
            status == ExecutionStatus.FAILED ||
            status == ExecutionStatus.CANCELLED) {
            throw new IllegalStateException("Execution is already in a terminal state");
        }
        this.failure = failure;
        this.status = ExecutionStatus.FAILED;
        this.endTime = Instant.now();
    }
    public void addCommandResult(CommandResult result) {
        if (status != ExecutionStatus.RUNNING) {
            throw new IllegalStateException("Command results can only be added while execution is running");
        }

        commandResults.add(Objects.requireNonNull(result));
    }

    public List<CommandResult> getCommandResults() {
        return Collections.unmodifiableList(commandResults);
    }

    public String getExecutionId() {
        return executionId;
    }

    public Instant getStartTime() {
        return startTime;
    }

    public Instant getEndTime() {
        return endTime;
    }

    public ExecutionStatus getStatus() {
        return status;
    }

    public Throwable getFailure() {
        return failure;
    }

    public void initialize() {
        if (status != ExecutionStatus.CREATED) {
            throw new IllegalStateException("Only created executions can be initialized");
        }
        this.status = ExecutionStatus.INITIALIZING;
    }
}
