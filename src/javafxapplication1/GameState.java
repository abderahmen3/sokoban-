package javafxapplication1;

import javafx.scene.input.KeyEvent;

public interface GameState {
    void enter(GameContext context);

    void exit(GameContext context);

    void handleKeyPressed(GameContext context, KeyEvent event);

    void handleKeyReleased(GameContext context, KeyEvent event);
}
