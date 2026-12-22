package com.parabox.state;


import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.VBox;
import com.parabox.application.GameContext;
import com.parabox.factory.LevelEntry;
import com.parabox.theme.Theme;

public final class MenuState implements GameState {
    @Override
    public void enter(GameContext context) {
        Label title = new Label("ParaBox's Clone!");
        title.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: white;");

        ListView<LevelEntry> levelList = new ListView<>();
        levelList.getItems().addAll(context.getAvailableLevels());
        levelList.setPrefHeight(120);

        ComboBox<Theme> themeList = new ComboBox<>();
        themeList.getItems().addAll(Theme.values());
        themeList.setValue(Theme.DEFAULT);
        themeList.setPrefWidth(200);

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
            context.startLevel(selectedLevel.path().toString(), themeList.getValue());
        });
        quitButton.setOnAction(event -> Platform.exit());

        VBox menu = new VBox(15, title, levelList, themeList, startButton, quitButton);
        menu.setAlignment(Pos.CENTER);
        menu.setPadding(new Insets(20));
        menu.setStyle("-fx-background-color: linear-gradient(to bottom, #1e1e1e, #2b2b2b);");

        context.setTitle("ParaBox's Clone");
        context.setScene(new Scene(menu, 350, 300));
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
