package com.parabox.strategy;

import com.parabox.model.Direction;

public final class NormalMovementStrategy implements MovementStrategy {
    @Override
    public Direction apply(Direction direction) {
        return direction;
    }
}
