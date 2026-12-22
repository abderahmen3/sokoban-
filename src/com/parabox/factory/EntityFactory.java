package com.parabox.factory;


import com.parabox.model.Box;
import com.parabox.model.Entité;
import com.parabox.model.Goal;
import com.parabox.model.Player;
import com.parabox.model.Wall;

public final class EntityFactory {
    public Entité create(int code, int row, int col) {
        return switch (code) {
            case 0 -> new Player(row, col);
            case 1 -> null;
            case 2 -> new Wall(row, col);
            case 3 -> new Box(row, col);
            case 4 -> new Goal(row, col);
            default -> throw new IllegalArgumentException("Unknown entity code: " + code);
        };
    }
}
