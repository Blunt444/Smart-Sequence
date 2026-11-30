package com.sequence;

import java.util.ArrayList;
import java.util.List;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

/**
 * JavaFX App
 */
public class App extends Application {

    @Override
    public void start(Stage stage) {

        Board board = new Board();
        board.createBoard();

        Deck deck = new Deck();
        deck.generateDeck();

        List<Player> players = new ArrayList<>();
        for (int i = 0; i < 4; i++) {
            Player player = new Player(String.valueOf(i), i % 2 == 0 ? Player.Team.BLUE : Player.Team.RED);
            players.add(player);

            for (int count = 0; count < 6; count++) {
                player.addCardToHand(deck.draw());
            }
        }

        BorderPane root = new BorderPane();
        root.setCenter(createBoardView(board));

        Scene primaryScene = new Scene(root, 1200, 600);
        stage.setTitle("Smart Sequence");
        stage.setScene(primaryScene);
        stage.show();

        int iteration = 0;
        while (true) {
            int currentPlayerIdx = iteration % 4;

            Player player = players.get(currentPlayerIdx);

            GridPane grid = createHandView(player.getHand());

            root.setBottom(grid);

            iteration++;

            break;
        }
    }

    private GridPane createHandView(List<Card> hand) {
        GridPane grid = new GridPane();
        grid.setHgap(4);
        grid.setAlignment(Pos.CENTER);

        int col = 0;
        for (Card card : hand) {
            Label label = new Label(card.toString());
            StackPane stackPane = new StackPane(label);
            stackPane.setPrefSize(60, 70);
            stackPane.setStyle("-fx-background-color: white; -fx-border-color: black;");

            grid.add(stackPane, col++, 0);
        }

        return grid;
    }

    private GridPane createBoardView(Board board) {
        GridPane grid = new GridPane();
        grid.setHgap(4);
        grid.setVgap(4);
        grid.setAlignment(Pos.CENTER);

        for (int row = 0; row < 10; row++) {
            for (int col = 0; col < 10; col++) {
                Card card = board.getCard(row, col);
                Label label = new Label(card == null ? "FREE" : card.toString());

                StackPane cell = new StackPane(label);
                cell.setPrefSize(60, 70);
                cell.setStyle("-fx-background-color: white; -fx-border-color: black;");
                grid.add(cell, col, row);

            }

        }
        return grid;
    }

    public static void main(String[] args) {
        launch();
    }

}
