package com.parabox.application;


import javafx.application.Application;
import javafx.stage.Stage;

public class paraboxClone extends Application {
    @Override
    public void start(Stage primaryStage) {
        primaryStage.show();
        new GameContext(primaryStage).start();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
