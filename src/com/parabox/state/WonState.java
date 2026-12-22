package com.parabox.state;


import com.parabox.application.GameContext;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.VBox;

public final class WonState implements GameState {
    @Override
    public void enter(GameContext context) {
        Label message = new Label("You Won Congratulations!");
        message.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");

        Button menuButton = new Button("Back to Menu");
        menuButton.setPrefWidth(200);
        menuButton.setOnAction(event -> context.showMenu());

        VBox layout = new VBox(20, message, menuButton);
        layout.setAlignment(Pos.CENTER);
        layout.setPadding(new Insets(20));

        context.setTitle("ParaBox's Clone - You Won");
        context.setScene(new Scene(layout, 350, 300));
    }

    @Override
    public void exit(GameContext context) {
    }

    @Override
    public void handleKeyPressed(GameContext context, KeyEvent event) {
    }

    @Override
    public void handleKeyReleased(GameContext context, KeyEvent event) {
    }
}
