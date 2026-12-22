package com.parabox.command;


public interface GameCommand {
    boolean execute();

    void undo();
}
