package Tools;

import Structures.Entité;
import Structures.Goal;
import Structures.Player;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Scanner;

public final class LevelFactory {
    private static final int ROWS = 16;
    private static final int COLS = 16;

    private final EntityFactory entityFactory;

    public LevelFactory() {
        this(new EntityFactory());
    }

    LevelFactory(EntityFactory entityFactory) {
        this.entityFactory = entityFactory;
    }

    public GameModel create(String filename) {
        Entité[][] map = new Entité[ROWS][COLS];
        List<Goal> goals = new ArrayList<>();
        Player player = null;

        try (Scanner scanner = new Scanner(new File(filename))) {
            for (int row = 0; row < ROWS; row++) {
                for (int col = 0; col < COLS; col++) {
                    int code = scanner.nextInt();
                    if (code == 0) {
                        player = new Player(row, col);
                    } else if (code == 4) {
                        goals.add(new Goal(row, col));
                    } else {
                        map[row][col] = entityFactory.create(code, row, col);
                    }
                }
            }
        } catch (FileNotFoundException e) {
            throw new IllegalArgumentException("Map file not found: " + filename, e);
        } catch (NoSuchElementException e) {
            throw new IllegalArgumentException("Invalid map file: " + filename, e);
        }

        if (player == null) {
            throw new IllegalArgumentException("Map has no player position: " + filename);
        }

        return new GameModel(map, goals, player);
    }
}
