package com.parabox.command;


public final class CommandInvoker {
    public void execute(GameCommand command) {
        command.execute();
    }
}
