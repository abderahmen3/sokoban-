package com.parabox.factory;


import com.parabox.model.Box;
import com.parabox.model.Entité;
import com.parabox.model.GameModel;
import com.parabox.model.Goal;
import com.parabox.model.Player;
import com.parabox.model.Wall;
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
        boolean multiplePlayers = false;

        try (Scanner scanner = new Scanner(new File(filename))) {
            for (int row = 0; row < ROWS; row++) {
                for (int col = 0; col < COLS; col++) {
                    int code = scanner.nextInt();
                    Entité entity = entityFactory.create(code, row, col);

                    if (entity instanceof Player createdPlayer) {
                        if (player != null) {
                            multiplePlayers = true;
                        } else {
                            player = createdPlayer;
                        }
                    } else if (entity instanceof Goal goal) {
                        goals.add(goal);
                    } else if (entity instanceof Wall || entity instanceof Box) {
                        map[row][col] = entity;
                    }
                }
            }
        } catch (FileNotFoundException e) {
            throw new IllegalArgumentException("Map file not found: " + filename, e);
        } catch (NoSuchElementException e) {
            throw new IllegalArgumentException("Invalid map file: " + filename, e);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid map file: " + filename, e);
        }

        if (multiplePlayers) {
            throw new IllegalArgumentException(
                    "Map has more than one player: " + filename);
        }

        if (player == null) {
            throw new IllegalArgumentException("Map has no player position: " + filename);
        }

        return new GameModel(map, goals, player);
    }
}
