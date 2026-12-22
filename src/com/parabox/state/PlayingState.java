package com.parabox.state;


import com.parabox.application.GameContext;
import com.parabox.model.Direction;
import com.parabox.view.GameView;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

public final class PlayingState implements GameState {
    private Button undoButton;
    private Pane pauseOverlay;

    @Override
    public void enter(GameContext context) {
        GameView gameView = context.getView();
        undoButton = new Button("Undo");
        undoButton.setDisable(true);
        undoButton.setOnAction(event -> undo(context));

        Button stopButton = new Button("Stop Game");
        stopButton.setOnAction(event -> showPauseMenu());

        HBox controls = new HBox(10, undoButton, stopButton);
        VBox gameLayout = new VBox(10, gameView.getRoot(), controls);

        pauseOverlay = createPauseOverlay(context);
        pauseOverlay.setVisible(false);

        StackPane layout = new StackPane(gameLayout, pauseOverlay);
        Scene scene = new Scene(layout, 512, 560);
        scene.setOnKeyPressed(context::handleKeyPressed);
        scene.setOnKeyReleased(context::handleKeyReleased);

        context.setTitle("ParaBox's Clone - Game");
        context.setScene(scene);
        gameView.render();
        gameView.getRoot().requestFocus();
    }

    @Override
    public void exit(GameContext context) {
    }

    @Override
    public void handleKeyPressed(GameContext context, KeyEvent event) {
        if (pauseOverlay.isVisible()) {
            if (event.getCode() == KeyCode.ESCAPE) {
                hidePauseMenu();
            }
            return;
        }

        if (isUndoKey(event)) {
            undo(context);
            return;
        }

        Direction direction = toDirection(event.getCode());
        if (direction == null) {
            return;
        }

        context.getController().move(direction);
        context.getView().render();
        undoButton.setDisable(!context.getController().canUndo());

        if (context.getController().isWon()) {
            context.showWin();
        }
    }

    @Override
    public void handleKeyReleased(GameContext context, KeyEvent event) {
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

    private void undo(GameContext context) {
        context.getController().undo();
        context.getView().render();
        undoButton.setDisable(!context.getController().canUndo());
    }

    private Pane createPauseOverlay(GameContext context) {
        Label title = new Label("Game Paused");
        title.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");

        Button resumeButton = new Button("Resume");
        resumeButton.setPrefWidth(180);
        resumeButton.setOnAction(event -> hidePauseMenu());

        Button menuButton = new Button("Back to Menu");
        menuButton.setPrefWidth(180);
        menuButton.setOnAction(event -> context.showMenu());

        VBox menu = new VBox(15, title, resumeButton, menuButton);
        menu.setAlignment(javafx.geometry.Pos.CENTER);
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
}
