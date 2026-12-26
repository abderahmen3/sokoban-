package com.parabox.strategy;

import com.parabox.model.Direction;

public interface MovementStrategy {
    Direction apply(Direction direction);
}
