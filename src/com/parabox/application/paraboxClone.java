package com.parabox.application;


import javafx.application.Application;
import javafx.stage.Stage;

public class paraboxClone extends Application {
    @Override
    public void start(Stage primaryStage) {
        primaryStage.show();
        GameContext.getInstance(primaryStage).start();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
