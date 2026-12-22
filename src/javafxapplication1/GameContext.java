package javafxapplication1;

import Tools.CommandInvoker;
import Tools.GameController;
import Tools.GameModel;
import Tools.GameView;
import Tools.LevelFactory;
import Tools.LevelCatalog;
import Tools.LevelEntry;
import Tools.Theme;
import Tools.ThemeFactoryProvider;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.input.KeyEvent;
import javafx.stage.Stage;
import java.nio.file.Path;
import java.util.List;

public final class GameContext {
    private final Stage stage;
    private GameState state;
    private GameModel model;
    private GameView view;
    private GameController controller;

    public GameContext(Stage stage) {
        this.stage = stage;
    }

    public void start() {
        transitionTo(new MenuState());
    }

    public void transitionTo(GameState nextState) {
        if (state != null) {
            state.exit(this);
        }
        state = nextState;
        state.enter(this);
    }

    public void startLevel(String path, Theme theme) {
        try {
            model = new LevelFactory().create(path);
            view = new GameView(model, ThemeFactoryProvider.forTheme(theme).createAssets());
            controller = new GameController(model, new CommandInvoker());
            transitionTo(new PlayingState());
        } catch (IllegalArgumentException e) {
            showError(e.getMessage());
        }
    }

    public List<LevelEntry> getAvailableLevels() {
        try {
            return new LevelCatalog().discover(Path.of("src/resources"));
        } catch (IllegalStateException e) {
            showError(e.getMessage());
            return List.of();
        }
    }

    public void showMenu() {
        transitionTo(new MenuState());
    }

    public void showWin() {
        transitionTo(new WonState());
    }

    public void setScene(Scene scene) {
        stage.setScene(scene);
    }

    public void setTitle(String title) {
        stage.setTitle(title);
    }

    public void handleKeyPressed(KeyEvent event) {
        state.handleKeyPressed(this, event);
    }

    public void handleKeyReleased(KeyEvent event) {
        state.handleKeyReleased(this, event);
    }

    public GameView getView() {
        return view;
    }

    public GameController getController() {
        return controller;
    }

    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR, message, ButtonType.OK);
        alert.showAndWait();
    }
}
