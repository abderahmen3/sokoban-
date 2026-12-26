package com.parabox.model;

import com.parabox.strategy.MovementStrategy;
import com.parabox.strategy.NormalMovementStrategy;
import com.parabox.strategy.ReverseMovementStrategy;

public enum GameMode {
    NORMAL("Normal"),
    REVERSE("Reverse");

    private final String displayName;

    GameMode(String displayName) {
        this.displayName = displayName;
    }

    public MovementStrategy createStrategy() {
        return switch (this) {
            case NORMAL -> new NormalMovementStrategy();
            case REVERSE -> new ReverseMovementStrategy();
        };
    }

    @Override
    public String toString() {
        return displayName;
    }
}
