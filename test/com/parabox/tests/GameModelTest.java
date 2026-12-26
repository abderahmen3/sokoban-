package com.parabox.tests;

import com.parabox.factory.EntityFactory;
import com.parabox.factory.LevelCatalog;
import com.parabox.factory.LevelEntry;
import com.parabox.factory.LevelFactory;
import com.parabox.command.CommandInvoker;
import com.parabox.command.MoveCommand;
import com.parabox.controller.GameController;
import com.parabox.model.Box;
import com.parabox.model.Direction;
import com.parabox.model.Entité;
import com.parabox.model.GameModel;
import com.parabox.model.Goal;
import com.parabox.model.Player;
import com.parabox.model.Wall;
import com.parabox.strategy.ReverseMovementStrategy;
import com.parabox.theme.Theme;
import com.parabox.theme.ThemeAssets;
import com.parabox.theme.ThemeFactoryProvider;
import java.util.List;
import java.nio.file.Path;

public final class GameModelTest {
    public static void main(String[] args) {
        testBoxPushAndWin();
        testWallBlocksMovement();
        testLevelFactory();
        testHarderLevelFactory();
        testLevelCatalog();
        testEntityFactory();
        testUndo();
        testReverseMovementStrategy();
        testReverseControllerMovement();
        testThemeFactories();
        System.out.println("GameModelTest passed");
    }

    private static void testBoxPushAndWin() {
        Entité[][] map = new Entité[16][16];
        map[1][2] = new Box(1, 2);
        Player player = new Player(1, 1);
        GameModel model = new GameModel(map, List.of(new Goal(1, 3)), player);

        model.move(Direction.RIGHT);

        assertEquals(2, player.getCol(), "Player should move onto the old box position");
        assertTrue(map[1][3] instanceof Box, "Box should move onto the goal");
        assertTrue(model.isWon(), "The level should be won");
    }

    private static void testWallBlocksMovement() {
        Entité[][] map = new Entité[16][16];
        map[1][2] = new Wall(1, 2);
        Player player = new Player(1, 1);
        GameModel model = new GameModel(map, List.of(new Goal(1, 3)), player);

        model.move(Direction.RIGHT);

        assertEquals(1, player.getCol(), "Player should not pass through a wall");
    }

    private static void testLevelFactory() {
        GameModel model = new LevelFactory().create("src/resources/level1.txt");

        assertTrue(model.getPlayer() != null, "Factory should load the player");
        assertTrue(model.getGoals().size() == 2, "Factory should load level goals");
    }

    private static void testHarderLevelFactory() {
        GameModel level1 = new LevelFactory().create("src/resources/level1.txt");
        GameModel level2 = new LevelFactory().create("src/resources/level2.txt");

        assertEquals(2, level1.getGoals().size(),
                "Level 1 should contain two goals");
        assertEquals(3, level2.getGoals().size(),
                "Level 2 should contain three goals");
    }

    private static void testLevelCatalog() {
        List<LevelEntry> levels = new LevelCatalog().discover(Path.of("src/resources"));

        assertEquals(2, levels.size(), "Catalog should discover two levels");
        assertEquals(1, levels.get(0).number(), "Level 1 should be first");
        assertEquals(2, levels.get(1).number(), "Level 2 should be second");
    }

    private static void testEntityFactory() {
        EntityFactory factory = new EntityFactory();

        assertTrue(factory.create(0, 1, 2) instanceof Player,
                "Factory should create a player");
        assertTrue(factory.create(2, 1, 2) instanceof Wall,
                "Factory should create a wall");
        assertTrue(factory.create(3, 1, 2) instanceof Box,
                "Factory should create a box");
        assertTrue(factory.create(4, 1, 2) instanceof Goal,
                "Factory should create a goal");
        assertTrue(factory.create(1, 1, 2) == null,
                "Factory should represent an empty tile with null");
    }

    private static void testThemeFactories() {
        ThemeAssets defaultAssets = ThemeFactoryProvider.forTheme(Theme.DEFAULT).createAssets();
        ThemeAssets iceAssets = ThemeFactoryProvider.forTheme(Theme.ICE).createAssets();

        assertEquals(400, (int) defaultAssets.player().getWidth(),
                "Default player image should load");
        assertEquals(420, (int) iceAssets.player().getWidth(),
                "Ice player image should load");
        assertEquals(270, (int) iceAssets.goal().getWidth(),
                "Ice theme should use the default goal image");
    }

    private static void testUndo() {
        Entité[][] map = new Entité[16][16];
        map[1][2] = new Box(1, 2);
        Player player = new Player(1, 1);
        GameModel model = new GameModel(map, List.of(new Goal(1, 3)), player);
        CommandInvoker invoker = new CommandInvoker();

        invoker.execute(new MoveCommand(model, Direction.RIGHT));

        assertEquals(2, player.getCol(), "Move should update the player");
        assertTrue(invoker.canUndo(), "Successful move should be undoable");

        invoker.undo();

        assertEquals(1, player.getCol(), "Undo should restore the player");
        assertTrue(map[1][2] instanceof Box, "Undo should restore the box position");
        assertTrue(map[1][3] == null, "Undo should clear the pushed box destination");
        assertTrue(!invoker.canUndo(), "Undo history should be empty");

        map[1][2] = new Wall(1, 2);
        invoker.execute(new MoveCommand(model, Direction.RIGHT));
        assertTrue(!invoker.canUndo(), "Blocked moves should not be undoable");
    }

    private static void testReverseMovementStrategy() {
        ReverseMovementStrategy strategy = new ReverseMovementStrategy();

        assertTrue(strategy.apply(Direction.UP) == Direction.DOWN,
                "Reverse mode should turn up into down");
        assertTrue(strategy.apply(Direction.DOWN) == Direction.UP,
                "Reverse mode should turn down into up");
        assertTrue(strategy.apply(Direction.LEFT) == Direction.RIGHT,
                "Reverse mode should turn left into right");
        assertTrue(strategy.apply(Direction.RIGHT) == Direction.LEFT,
                "Reverse mode should turn right into left");
    }

    private static void testReverseControllerMovement() {
        Entité[][] map = new Entité[16][16];
        Player player = new Player(1, 2);
        GameModel model = new GameModel(map, List.of(), player);
        GameController controller = new GameController(model,
                new CommandInvoker(), new ReverseMovementStrategy());

        controller.move(Direction.RIGHT);

        assertEquals(1, player.getCol(),
                "Reverse mode should move left when right is pressed");
    }

    private static void assertTrue(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }

    private static void assertEquals(int expected, int actual, String message) {
        if (expected != actual) {
            throw new AssertionError(message + ": expected " + expected + ", got " + actual);
        }
    }
}
