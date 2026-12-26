package com.parabox.strategy;

import com.parabox.model.Direction;

public final class ReverseMovementStrategy implements MovementStrategy {
    @Override
    public Direction apply(Direction direction) {
        return switch (direction) {
            case UP -> Direction.DOWN;
            case DOWN -> Direction.UP;
            case LEFT -> Direction.RIGHT;
            case RIGHT -> Direction.LEFT;
        };
    }
}
