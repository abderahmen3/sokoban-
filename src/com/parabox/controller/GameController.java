package com.parabox.controller;


import com.parabox.command.CommandInvoker;
import com.parabox.command.MoveCommand;
import com.parabox.model.Direction;
import com.parabox.model.GameModel;
import com.parabox.strategy.MovementStrategy;

public final class GameController {
    private final GameModel model;
    private final CommandInvoker invoker;
    private final MovementStrategy movementStrategy;

    public GameController(GameModel model, CommandInvoker invoker,
                          MovementStrategy movementStrategy) {
        this.model = model;
        this.invoker = invoker;
        this.movementStrategy = movementStrategy;
    }

    public void move(Direction direction) {
        invoker.execute(new MoveCommand(model, movementStrategy.apply(direction)));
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
