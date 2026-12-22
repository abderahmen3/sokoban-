package com.parabox.controller;


import com.parabox.command.CommandInvoker;
import com.parabox.command.MoveCommand;
import com.parabox.model.Direction;
import com.parabox.model.GameModel;

public final class GameController {
    private final GameModel model;
    private final CommandInvoker invoker;

    public GameController(GameModel model, CommandInvoker invoker) {
        this.model = model;
        this.invoker = invoker;
    }

    public void move(Direction direction) {
        invoker.execute(new MoveCommand(model, direction));
    }

    public boolean isWon() {
        return model.isWon();
    }

    public void undo() {
        invoker.undo();
    }

    public boolean canUndo() {
        return invoker.canUndo();
    }
}
