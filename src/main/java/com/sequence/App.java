package com.sequence;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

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
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;

/**
 * JavaFX App
 */
public class App extends Application {

    private Timeline turnTimer;
    private int secondsLeft;
    private int iteration = 0;
    private final List<Player> players = new ArrayList<>();
    private final Deck deck = new Deck();
    private Board board = new Board();
    private Player currentPlayer;
    private Card lockedCard;
    private boolean isCardDrawed = false;
    private boolean isMarkerPlaced = false;

    private Label playerName = new Label();
    private Label playerTeam = new Label();
    private final Label timerLabel = new Label();

    private BorderPane root = new BorderPane();

    private Map<String, Integer> matches = new HashMap<>();

    @Override
    public void start(Stage stage) {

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

        for (Player.Team team : Player.Team.values()) {
            matches.put(team, 0);
        }

        root.setCenter(createBoardView(board, root));

        Scene primaryScene = new Scene(root, 1200, 600);
        stage.setTitle("Smart Sequence");
        stage.setScene(primaryScene);
        stage.show();

        StackPane header = new StackPane();

        StackPane.setMargin(playerName, new Insets(0, 0, 0, 10));
        StackPane.setMargin(playerTeam, new Insets(0, 10, 0, 0));

        StackPane.setAlignment(playerName, Pos.TOP_LEFT);
        StackPane.setAlignment(timerLabel, Pos.TOP_CENTER);
        StackPane.setAlignment(playerTeam, Pos.TOP_RIGHT);

        header.getChildren().setAll(playerName, timerLabel, playerTeam);
        root.setTop(header);

        nextTurn();

    }

    private void nextTurn() {

        int currentPlayerIdx = iteration % players.size();
        currentPlayer = getCurrentPlayer(currentPlayerIdx);

        lockedCard = null;
        isCardDrawed = false;
        isMarkerPlaced = false;

        GridPane grid = createHandView();
        createDeckView(root);

        playerName.setText("Player Name : " + currentPlayer.getName());
        playerTeam.setText("Player Team : " + currentPlayer.getTeam().toString());

        root.setBottom(grid);
        startTurnTimer();
        iteration++;
    }

    private Player getCurrentPlayer(int currentPlayerIdx) {
        return players.get(currentPlayerIdx);
    }

    private void createDeckView(BorderPane root) {
        Label label = new Label(deck.isDeckEmpty() ? "Empty" : "Draw");
        StackPane cell = new StackPane(label);
        cell.setOnMouseClicked(e -> {
            if (e.getClickCount() == 2 && isMarkerPlaced && !isCardDrawed && currentPlayer.getHand().size() < 6) {
                isCardDrawed = true;
                label.setText(deck.isDeckEmpty() ? "Empty" : "Draw");
                currentPlayer.addCardToHand(deck.draw());
                nextTurn();
            }
        });

        cell.setPrefSize(60, 70);
        cell.setMaxSize(60, 70);
        cell.setStyle("-fx-background-color: white; -fx-border-color: black;");
        BorderPane.setAlignment(cell, Pos.CENTER);
        root.setLeft(cell);
    }

    private void startTurnTimer() {
        stopTurnTimer();
        secondsLeft = 30;
        timerLabel.setText("Time Left " + secondsLeft + "s");

        turnTimer = new Timeline(new KeyFrame(javafx.util.Duration.seconds(1), e -> {
            secondsLeft--;
            timerLabel.setText("Time Left " + secondsLeft + "s");

            if (secondsLeft == 0) {
                nextTurn();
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

    private GridPane createHandView() {
        GridPane grid = new GridPane();
        grid.setHgap(4);
        grid.setAlignment(Pos.CENTER);

        int col = 0;
        for (Card card : currentPlayer.getHand()) {
            Label label = new Label(card.toString());
            StackPane stackPane = new StackPane(label);
            stackPane.setPrefSize(60, 70);
            stackPane.setStyle("-fx-background-color: white; -fx-border-color: black;");

            stackPane.setOnMouseClicked(e -> {
                if (e.getClickCount() == 2) {

                    if (lockedCard != null) {
                        for (Node node : grid.getChildren()) {
                            StackPane sp = (StackPane) node;
                            sp.setStyle("-fx-background-color: white; -fx-border-color: black;");
                        }
                    }

                    lockedCard = card;
                    stackPane.setStyle("-fx-background-color: white; -fx-border-color: black; -fx-border-width: 4;");
                    highlightCardInBoard(lockedCard);
                }
            });

            grid.add(stackPane, col++, 0);
        }

        return grid;
    }

    private void highlightCardInBoard(Card target) {
        Node centerNode = root.getCenter();
        GridPane grid = (GridPane) centerNode;

        for (Node node : grid.getChildren()) {
            node.setStyle("-fx-background-color: white; -fx-border-color: black;");
            for (Node childNode : ((StackPane) node).getChildren()) {
                if (childNode instanceof Label) {
                    Label textLabel = (Label) childNode;
                    if (textLabel.getText().equals(target.toString())) {
                        node.setStyle("-fx-background-color: white; -fx-border-color: black; -fx-border-width: 4;");
                    }
                }
            }
        }

    }

    private void checkForMatch(int row, int col, String teamCode) {

        // boolean isMatch = true;
        // if (row - 5 >= 0) {
        //     for (int left = row; left >= 0; left--) {
        //         if (!teamCode.equals(board.getTeamCode(left, col))) {
        //             isMatch = false;
        //         }
        //     }
        //     if (isMatch) {
        //         incrementMatchCount(teamCode);
        //     }
        // }
        // isMatch = true;
        // if (row + 5 < 10) {
        //     for (int right = row; right < 10; right++) {
        //         if (!teamCode.equals(board.getTeamCode(right, col))) {
        //             isMatch = false;
        //         }
        //     }
        //     if (isMatch) {
        //         incrementMatchCount(teamCode);
        //     }
        // }
        // isMatch = true;
        // if (col - 5 >= 0) {
        //     for (int top = col; top >= 0; top--) {
        //         if (!teamCode.equals(board.getTeamCode(row, top))) {
        //             isMatch = false;
        //         }
        //     }
        //     if (isMatch) {
        //         incrementMatchCount(teamCode);
        //     }
        // }
        // isMatch = true;
        // if (col + 5 < 10) {
        //     for (int bottom = col; bottom < 10; bottom++) {
        //         if (!teamCode.equals(board.getTeamCode(row, bottom))) {
        //             isMatch = false;
        //         }
        //     }
        //     if (isMatch) {
        //         incrementMatchCount(teamCode);
        //     }
        // }
        // isMatch = true;
        // if()
        int leftCount = 0;
        int rightCount = 0;

        for (int left = row - 1; left >= 0 && isTeam(left, col, teamCode); left--) {
            leftCount++;
        }

        for (int right = row + 1; right < 10 && isTeam(right, col, teamCode); right++) {
            rightCount++;
        }

        score(leftCount, rightCount, teamCode);

        int topCount = 0;
        int bottomCount = 0;

        for (int top = col; top >= 0 && isTeam(row, top, teamCode); top--) {
            topCount++;
        }

        for (int bottom = col; bottom < 10 && isTeam(row, bottom, teamCode); bottom++) {
            bottomCount++;
        }
        score(topCount, bottomCount, teamCode);

        int a = 0;
        int b = 0;

        for (int i = 1; row - i >= 0 && col - i >= 0 && isTeam(row - i, col - i, teamCode); i++) {
            a++;
        }
        for (int i = 1; row + i < 10 && col - i < 10 && isTeam(row + i, col - i, teamCode); i++) {
            b++;
        }

        score(a, b, teamCode);

        int c = 0;
        int d = 0;

        for (int i = 1; row + i < 10 && col - i >= 0 && isTeam(row + i, col - i, teamCode); i++) {
            c++;
        }
        for (int i = 1; row - i >= 0 && col + i < 10 && isTeam(row - i, col + i, teamCode); i++) {
            d++;
        }

        score(c, d, teamCode);

    }

    private boolean isTeam(int row, int col, String teamCode) {
        return board.isCorner(row, col) || teamCode.equals(board.getTeamCode(row, col));
    }

    private void incrementMatchCount(String teamCode, int amount) {
        matches.put(teamCode, matches.getOrDefault(teamCode, 0) + amount);
        if (matches.getOrDefault(teamCode, 0) == 2) {
            System.out.println("Team Won " + teamCode);
        }
    }

    private void score(int side1, int side2, String teamCode) {
        int gained = lines(side1 + side2 + 1) - lines(side1) - lines(side2);
        if (gained > 0) {
            incrementMatchCount(teamCode, gained);
        }
    }

    private int lines(int length) {
        if (length >= 9) {
            return 2;
        }
        if (length >= 5) {
            return 1;
        }
        return 0;
    }

    private GridPane createBoardView(Board board, BorderPane root) {
        GridPane grid = new GridPane();
        grid.setHgap(4);
        grid.setVgap(4);
        grid.setAlignment(Pos.CENTER);

        for (int row = 0; row < 10; row++) {
            for (int col = 0; col < 10; col++) {
                Card card = board.getCard(row, col);
                Label label = new Label(card == null ? "FREE" : card.toString());

                StackPane cell = new StackPane(label);

                cell.setOnMouseClicked(e -> {
                    if (e.getClickCount() == 2 && lockedCard != null && !isMarkerPlaced) {
                        System.out.println("Board box cliced " + label);
                        if (card.toString().equals(lockedCard.toString())) {
                            System.out.println("match");
                            isMarkerPlaced = true;
                            Color color = currentPlayer.getTeam() == Player.Team.RED ? Color.rgb(220, 40, 40, 0.5) : Color.rgb(40, 80, 220, 0.5);
                            Circle chip = new Circle(20, color);

                            cell.getChildren().add(chip);
                            currentPlayer.removeCardFromHand(lockedCard);
                            root.setBottom(createHandView());
                            board.markCell(GridPane.getRowIndex(cell), GridPane.getColumnIndex(cell), currentPlayer.getTeam().toString());
                            checkForMatch(GridPane.getRowIndex(cell), GridPane.getColumnIndex(cell), currentPlayer.getTeam().toString());
                        }

                    }
                });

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
