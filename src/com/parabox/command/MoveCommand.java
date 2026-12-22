package com.parabox.command;


import com.parabox.model.Direction;
import com.parabox.model.GameModel;

public final class MoveCommand implements GameCommand {
    private final GameModel model;
    private final Direction direction;

    public MoveCommand(GameModel model, Direction direction) {
        this.model = model;
        this.direction = direction;
    }

    @Override
    public void execute() {
        model.move(direction);
    }
}
