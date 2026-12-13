package com.medaina.automation.core.context;

import org.junit.jupiter.api.Test;
import java.time.Instant;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertEquals;

class ExecutionContextTest {

    @Test
    void shouldCompleteExecutionSuccessfully() {
        ExecutionContext context = new ExecutionContext();

        context.initialize();
        context.start();
        context.complete();

        assertEquals(ExecutionStatus.COMPLETED, context.getStatus());
    }
    @Test
    void shouldFailExecutionWhenAnErrorOccurs() {
        ExecutionContext context = new ExecutionContext();

        context.initialize();
        context.start();
        context.fail(new RuntimeException("Test failure"));

        assertEquals(ExecutionStatus.FAILED, context.getStatus());
    }
    @Test
    void shouldRejectCompletionBeforeExecutionStarts() {
        ExecutionContext context = new ExecutionContext();

        assertThrows(IllegalStateException.class, context::complete);
    }
    @Test
    void shouldRegisterCommandResults() {
        ExecutionContext context = new ExecutionContext();
        context.initialize();
        context.start();

        Instant now = Instant.now();
        CommandResult result = new CommandResult(
                "Wait",
                CommandStatus.PASSED,
                now,
                now,
                null
        );

        context.addCommandResult(result);

        assertEquals(1, context.getCommandResults().size());
        assertEquals(result, context.getCommandResults().get(0));
    }
    @Test
    void shouldPreventExternalModificationOfCommandResults() {
        ExecutionContext context = new ExecutionContext();
        context.initialize();
        context.start();

        assertThrows(
                UnsupportedOperationException.class,
                () -> context.getCommandResults().add(null)
        );
    }
}