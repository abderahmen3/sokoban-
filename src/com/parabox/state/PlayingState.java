package com.parabox.state;


import com.parabox.application.GameContext;
import com.parabox.model.Direction;
import com.parabox.view.GameView;
import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;

public final class PlayingState implements GameState {
    @Override
    public void enter(GameContext context) {
        GameView gameView = context.getView();
        Scene scene = new Scene(gameView.getRoot(), 512, 512);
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
        Direction direction = toDirection(event.getCode());
        if (direction == null) {
            return;
        }

        context.getController().move(direction);
        context.getView().render();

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
}
