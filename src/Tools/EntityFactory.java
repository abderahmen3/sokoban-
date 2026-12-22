package Tools;

import Structures.Box;
import Structures.Entité;
import Structures.Wall;

public final class EntityFactory {
    public Entité create(int code, int row, int col) {
        return switch (code) {
            case 1 -> null;
            case 2 -> new Wall(row, col);
            case 3 -> new Box(row, col);
            default -> throw new IllegalArgumentException("Unknown entity code: " + code);
        };
    }
}
