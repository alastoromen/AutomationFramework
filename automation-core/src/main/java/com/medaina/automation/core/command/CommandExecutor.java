package com.medaina.automation.core.command;

import com.medaina.automation.core.context.CommandResult;
import com.medaina.automation.core.context.CommandStatus;
import com.medaina.automation.core.context.ExecutionContext;
import com.medaina.automation.core.context.ExecutionStatus;

import java.time.Instant;
import java.util.Objects;

public final class CommandExecutor {

    public void execute(
            String commandName,
            ExecutionContext context,
            Runnable action
    ) {
        Objects.requireNonNull(commandName, "Command name cannot be null");
        Objects.requireNonNull(context, "Execution context cannot be null");
        Objects.requireNonNull(action, "Command action cannot be null");

        if (context.getStatus() != ExecutionStatus.RUNNING) {
            throw new IllegalStateException("Execution is not running");
        }

        Instant startTime = Instant.now();

        try {
            action.run();

            context.addCommandResult(new CommandResult(
                    commandName,
                    CommandStatus.PASSED,
                    startTime,
                    Instant.now(),
                    null
            ));

        } catch (RuntimeException | Error exception) {
            context.addCommandResult(new CommandResult(
                    commandName,
                    CommandStatus.FAILED,
                    startTime,
                    Instant.now(),
                    exception
            ));

            throw exception;
        }
    }
}