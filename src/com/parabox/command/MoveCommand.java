package com.parabox.command;


import com.parabox.model.Direction;
import com.parabox.model.GameModel;

public final class MoveCommand implements GameCommand {
    private final GameModel model;
    private final Direction direction;
    private GameModel.Snapshot snapshot;

    public MoveCommand(GameModel model, Direction direction) {
        this.model = model;
        this.direction = direction;
    }

    @Override
    public boolean execute() {
        snapshot = model.captureState();
        return model.move(direction);
    }

    @Override
    public void undo() {
        if (snapshot != null) {
            model.restore(snapshot);
            snapshot = null;
        }
    }
}
