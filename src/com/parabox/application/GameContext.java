package com.parabox.application;


import com.parabox.command.CommandInvoker;
import com.parabox.controller.GameController;
import com.parabox.factory.LevelCatalog;
import com.parabox.factory.LevelEntry;
import com.parabox.factory.LevelFactory;
import com.parabox.model.Direction;
import com.parabox.model.GameModel;
import com.parabox.model.GameMode;
import com.parabox.theme.Theme;
import com.parabox.theme.ThemeFactoryProvider;
import com.parabox.view.GameView;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import java.nio.file.Path;
import java.util.List;

public final class GameContext {
    private static GameContext instance;

    private final Stage stage;
    private GameModel model;
    private GameView view;
    private GameController controller;
    private Button undoButton;
    private Pane pauseOverlay;

    private GameContext(Stage stage) {
        this.stage = stage;
    }

    public static synchronized GameContext getInstance(Stage stage) {
        if (instance == null) {
            instance = new GameContext(stage);
        }
        return instance;
    }

    public void start() {
        showMenu();
    }

    public void startLevel(String path, Theme theme, GameMode gameMode) {
        try {
            model = new LevelFactory().create(path);
            view = new GameView(model, ThemeFactoryProvider.forTheme(theme).createAssets());
            controller = new GameController(model, new CommandInvoker(),
                    gameMode.createStrategy());
            showGame();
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
        Label title = new Label("ParaBox's Clone!");
        title.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; "
                + "-fx-text-fill: white;");

        ListView<LevelEntry> levelList = new ListView<>();
        levelList.getItems().addAll(getAvailableLevels());
        levelList.setPrefHeight(120);

        ComboBox<Theme> themeList = new ComboBox<>();
        themeList.getItems().addAll(Theme.values());
        themeList.setValue(Theme.DEFAULT);
        themeList.setPrefWidth(200);

        ComboBox<GameMode> gameModeList = new ComboBox<>();
        gameModeList.getItems().addAll(GameMode.values());
        gameModeList.setValue(GameMode.NORMAL);
        gameModeList.setPrefWidth(200);

        Button startButton = new Button("Start Game");
        Button quitButton = new Button("Quit");
        startButton.setPrefWidth(200);
        quitButton.setPrefWidth(200);
        startButton.setDisable(true);

        levelList.getSelectionModel().selectedItemProperty()
                .addListener((observable, oldValue, newValue)
                        -> startButton.setDisable(newValue == null));

        startButton.setOnAction(event -> {
            LevelEntry selectedLevel = levelList.getSelectionModel().getSelectedItem();
            startLevel(selectedLevel.path().toString(), themeList.getValue(),
                    gameModeList.getValue());
        });
        quitButton.setOnAction(event -> Platform.exit());

        VBox menu = new VBox(15, title, levelList, themeList, gameModeList,
                startButton, quitButton);
        menu.setAlignment(Pos.CENTER);
        menu.setPadding(new Insets(20));
        menu.setStyle("-fx-background-color: linear-gradient(to bottom, "
                + "#1e1e1e, #2b2b2b);");

        setTitle("ParaBox's Clone");
        setScene(new Scene(menu, 350, 340));
    }

    public void showWin() {
        Label message = new Label("You Won Congratulations!");
        message.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");

        Button exitButton = new Button("Exit Game");
        exitButton.setPrefWidth(200);
        exitButton.setOnAction(event -> Platform.exit());

        VBox layout = new VBox(20, message, exitButton);
        layout.setAlignment(Pos.CENTER);
        layout.setPadding(new Insets(20));

        setTitle("ParaBox's Clone - You Won");
        setScene(new Scene(layout, 350, 300));
    }

    public void setScene(Scene scene) {
        stage.setScene(scene);
    }

    public void setTitle(String title) {
        stage.setTitle(title);
    }

    public void handleKeyPressed(KeyEvent event) {
        if (pauseOverlay.isVisible()) {
            if (event.getCode() == KeyCode.ESCAPE) {
                hidePauseMenu();
            }
            return;
        }

        if (isUndoKey(event)) {
            undo();
            return;
        }

        Direction direction = toDirection(event.getCode());
        if (direction == null) {
            return;
        }

        controller.move(direction);
        view.render();
        undoButton.setDisable(!controller.canUndo());

        if (controller.isWon()) {
            showWin();
        }
    }

    public void handleKeyReleased(KeyEvent event) {
    }

    public GameView getView() {
        return view;
    }

    public GameController getController() {
        return controller;
    }

    private void showGame() {
        undoButton = new Button("Undo");
        undoButton.setDisable(true);
        undoButton.setOnAction(event -> undo());

        Button stopButton = new Button("Stop Game");
        stopButton.setOnAction(event -> showPauseMenu());

        HBox controls = new HBox(10, undoButton, stopButton);
        VBox gameLayout = new VBox(10, view.getRoot(), controls);

        pauseOverlay = createPauseOverlay();
        pauseOverlay.setVisible(false);

        StackPane layout = new StackPane(gameLayout, pauseOverlay);
        Scene scene = new Scene(layout, 512, 560);
        scene.setOnKeyPressed(this::handleKeyPressed);
        scene.setOnKeyReleased(this::handleKeyReleased);

        setTitle("ParaBox's Clone - Game");
        setScene(scene);
        view.render();
        view.getRoot().requestFocus();
    }

    private Direction toDirection(KeyCode code) {
        if (code == KeyCode.Z || code == KeyCode.W || code == KeyCode.UP) {
            return Direction.UP;
        }
        if (code == KeyCode.S || code == KeyCode.DOWN) {
            return Direction.DOWN;
        }
        if (code == KeyCode.Q || code == KeyCode.A || code == KeyCode.LEFT) {
            return Direction.LEFT;
        }
        if (code == KeyCode.D || code == KeyCode.RIGHT) {
            return Direction.RIGHT;
        }
        return null;
    }

    private boolean isUndoKey(KeyEvent event) {
        return event.getCode() == KeyCode.U
                || event.getCode() == KeyCode.BACK_SPACE
                || (event.getCode() == KeyCode.Z && event.isShortcutDown());
    }

    private void undo() {
        controller.undo();
        view.render();
        undoButton.setDisable(!controller.canUndo());
    }

    private Pane createPauseOverlay() {
        Label title = new Label("Game Paused");
        title.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");

        Button resumeButton = new Button("Resume");
        resumeButton.setPrefWidth(180);
        resumeButton.setOnAction(event -> hidePauseMenu());

        Button menuButton = new Button("Back to Menu");
        menuButton.setPrefWidth(180);
        menuButton.setOnAction(event -> showMenu());

        VBox menu = new VBox(15, title, resumeButton, menuButton);
        menu.setAlignment(Pos.CENTER);
        menu.setStyle("-fx-background-color: rgba(30, 30, 30, 0.95);"
                + "-fx-padding: 24;");

        Pane overlay = new Pane(menu);
        menu.layoutXProperty().bind(
                overlay.widthProperty().subtract(menu.widthProperty()).divide(2));
        menu.layoutYProperty().bind(
                overlay.heightProperty().subtract(menu.heightProperty()).divide(2));
        overlay.setStyle("-fx-background-color: rgba(0, 0, 0, 0.55);");
        return overlay;
    }

    private void showPauseMenu() {
        pauseOverlay.setVisible(true);
        pauseOverlay.toFront();
    }

    private void hidePauseMenu() {
        pauseOverlay.setVisible(false);
    }

    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR, message, ButtonType.OK);
        alert.showAndWait();
    }
}
