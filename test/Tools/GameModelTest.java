package Tools;

import Structures.Box;
import Structures.Direction;
import Structures.Entité;
import Structures.Goal;
import Structures.Player;
import Structures.Wall;
import java.util.List;
import java.nio.file.Path;

public final class GameModelTest {
    public static void main(String[] args) {
        testBoxPushAndWin();
        testWallBlocksMovement();
        testLevelFactory();
        testHarderLevelFactory();
        testLevelCatalog();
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
