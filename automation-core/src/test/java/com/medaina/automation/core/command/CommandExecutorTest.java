package com.medaina.automation.core.command;

import com.medaina.automation.core.context.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;



class CommandExecutorTest {
    private final CommandExecutor commandExecutor = new CommandExecutor();

    @Test
    void shouldRegisterSuccessfulCommand() {
        ExecutionContext context = new ExecutionContext();
        context.initialize();
        context.start();


        commandExecutor.execute("Wait", context, () -> {});

        assertEquals(1, context.getCommandResults().size());
        assertEquals(
                CommandStatus.PASSED,
                context.getCommandResults().get(0).getStatus()
        );
    }
    @Test
    void shouldRegisterFailedCommand() {
        ExecutionContext context = new ExecutionContext();
        context.initialize();
        context.start();


        assertThrows(
                IllegalArgumentException.class,
                () -> commandExecutor.execute(
                        "Wait",
                        context,
                        () -> {
                            throw new IllegalArgumentException("Invalid duration");
                        }
                )
        );

        assertEquals(1, context.getCommandResults().size());
        assertEquals(
                CommandStatus.FAILED,
                context.getCommandResults().get(0).getStatus()
        );
    }
    @Test
    void shouldRejectCommandWhenExecutionIsNotRunning() {
        ExecutionContext context = new ExecutionContext();

        assertThrows(
                IllegalStateException.class,
                () -> commandExecutor.execute("Wait", context, () -> {})
        );

        assertTrue(context.getCommandResults().isEmpty());
    }
    @Test
    void shouldRegisterFailedCommandWhenActionThrowsError() {
        ExecutionContext context = new ExecutionContext();
        context.initialize();
        context.start();

        assertThrows(AssertionError.class, () ->
                commandExecutor.execute(
                        "Verify",
                        context,
                        () -> {
                            throw new AssertionError("Verification failed");
                        }
                )
        );

        assertEquals(1, context.getCommandResults().size());
        assertEquals(
                CommandStatus.FAILED,
                context.getCommandResults().get(0).getStatus()
        );
    }
}