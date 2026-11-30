package com.sequence;

import java.util.ArrayList;
import java.util.List;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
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

    private Timeline turnTimer;
    private int secondsLeft;
    private final Label timerLabel = new Label();
    private int iteration = 0;
    private final List<Player> players = new ArrayList<>();
    private final Deck deck = new Deck();
    private Player currentPlayer;
    private Card lockedCard;

    @Override
    public void start(Stage stage) {

        Board board = new Board();
        board.createBoard();

        deck.generateDeck();

        players.clear();

        for (int i = 0; i < 4; i++) {
            Player player = new Player(String.valueOf(i + 1), i % 2 == 0 ? Player.Team.BLUE : Player.Team.RED);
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

        StackPane header = new StackPane();
        root.setTop(header);

        nextTurn(header, root);

    }

    private void nextTurn(StackPane header, BorderPane root) {

        int currentPlayerIdx = iteration % players.size();
        currentPlayer = getCurrentPlayer(currentPlayerIdx);

        GridPane grid = createHandView(currentPlayer.getHand());

        Label playerName = new Label("Player Name : " + currentPlayer.getName());
        playerName.setId("playerName");
        Label playerTeam = new Label("Player Team : " + currentPlayer.getTeam().toString());
        playerTeam.setId("playerTeam");
        timerLabel.setId("timer");

        StackPane.setMargin(playerName, new Insets(0, 0, 0, 10));
        StackPane.setMargin(playerTeam, new Insets(0, 10, 0, 0));

        StackPane.setAlignment(playerName, Pos.TOP_LEFT);
        StackPane.setAlignment(timerLabel, Pos.TOP_CENTER);
        StackPane.setAlignment(playerTeam, Pos.TOP_RIGHT);

        header.getChildren().setAll(playerName, timerLabel, playerTeam);

        root.setBottom(grid);
        startTurnTimer(header, root);
        iteration++;
    }

    private Player getCurrentPlayer(int currentPlayerIdx) {
        return players.get(currentPlayerIdx);
    }

    private void startTurnTimer(StackPane header, BorderPane root) {
        stopTurnTimer();
        secondsLeft = 30;
        timerLabel.setText("Time Left " + secondsLeft + "s");

        turnTimer = new Timeline(new KeyFrame(javafx.util.Duration.seconds(1), e -> {
            secondsLeft--;
            timerLabel.setText("Time Left " + secondsLeft + "s");

            if (secondsLeft == 0) {
                nextTurn(header, root);
            }
        }));

        turnTimer.setCycleCount(30);
        turnTimer.play();
    }

    private void stopTurnTimer() {
        if (turnTimer != null) {
            turnTimer.stop();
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

            stackPane.setOnMouseClicked(e -> {
                if (e.getClickCount() == 2) {

                    if(lockedCard != null){
                        for(Node node : grid.getChildren()){
                            StackPane sp = (StackPane) node;
                            sp.setStyle("-fx-background-color: white; -fx-border-color: black;");
                        }
                    }

                    lockedCard = card;
                    stackPane.setStyle("-fx-background-color: white; -fx-border-color: black; -fx-border-width: 4;");
                }
            });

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
