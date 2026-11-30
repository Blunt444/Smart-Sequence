package com.sequence;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

/**
 * JavaFX App
 */
public class App extends Application {

    @Override
    public void start(Stage stage) {
        BorderPane root = new BorderPane();
        root.setTop(new Label("Player 1, red team"));
        root.setCenter(new Label("Board comes here"));
        root.setBottom(new Label("Hand comes here"));

        Scene primaryScene = new Scene(root, 1200,600);
        stage.setTitle("Smart Sequence");
        stage.setScene(primaryScene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }

}