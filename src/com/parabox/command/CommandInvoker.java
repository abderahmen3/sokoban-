package com.parabox.command;


import java.util.ArrayDeque;
import java.util.Deque;

public final class CommandInvoker {
    private final Deque<GameCommand> history = new ArrayDeque<>();

    public void execute(GameCommand command) {
        if (command.execute()) {
            history.push(command);
        }
    }

    public void undo() {
        if (!history.isEmpty()) {
            history.pop().undo();
        }
    }

    public boolean canUndo() {
        return !history.isEmpty();
    }
}
