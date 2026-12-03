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
import javafx.scene.Group;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.control.Label;
import javafx.scene.effect.ColorAdjust;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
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
    private int lockedCardColIdx = -1;
    private boolean isCardDrawed = false;
    private boolean isMarkerPlaced = false;
    private boolean isDeadCardSwapped = false;

    private Label playerName = new Label();
    private Label playerTeam = new Label();
    private final Label timerLabel = new Label();

    private BorderPane root = new BorderPane();

    private Map<String, Integer> matches = new HashMap<>();

    private boolean gameOver = false;
    private String winnerTeamCode = null;

    private Stage stage;

    private static final Font pixel_font = Font.loadFont(App.class.getResourceAsStream("fonts/LowresPixel-Regular.otf"), 16);

    private static final ColorAdjust dullEffect = new ColorAdjust();

    static {
        dullEffect.setBrightness(-0.3);
        dullEffect.setSaturation(-0.35);
    }

    private void createStartPage() {

        Canvas redCard = Sprites.cardSprite(4, 0, 70, 150);
        redCard.setRotate(-90);

        Canvas blueCard = Sprites.cardSprite(4, 4, 70, 150);
        blueCard.setRotate(-90);

        Group redWrapper = new Group(redCard);
        Group blueWrapper = new Group(blueCard);

        StackPane start = new StackPane();
        Label startLabel = new Label("Start");
        startLabel.setFont(Font.font(pixel_font.getFamily(), 24));
        start.getChildren().add(blueWrapper);
        start.getChildren().add(startLabel);

        StackPane quit = new StackPane();
        Label quitLabel = new Label("Quit");
        quitLabel.setFont(Font.font(pixel_font.getFamily(), 24));
        quit.getChildren().add(redWrapper);
        quit.getChildren().add(quitLabel);

        start.setOnMouseClicked(e -> {
            if (e.getClickCount() == 1) {
                startGame();
            }
        });
        quit.setOnMouseClicked(e -> {
            if (e.getClickCount() == 1) {
                stage.close();
            }
        });

        start.setOnMouseEntered(e -> {
            blueCard.setEffect(dullEffect);
        });

        start.setOnMouseExited(e -> {
            blueCard.setEffect(null);
        });

        quit.setOnMouseEntered(e -> {
            redCard.setEffect(dullEffect);
        });

        quit.setOnMouseExited(e -> {
            redCard.setEffect(null);
        });

        Label titleLabel = new Label("Smart Sequence");
        titleLabel.setFont(Font.font(pixel_font.getFamily(), 72));

        VBox title = new VBox(0, titleLabel);
        title.setAlignment(Pos.CENTER);
        title.setMaxSize(Region.USE_PREF_SIZE, Region.USE_PREF_SIZE);
        title.setMouseTransparent(true);

        VBox box = new VBox(10, start, quit);
        box.setAlignment(Pos.CENTER);
        box.setFillWidth(false);
        box.setMaxSize(Region.USE_PREF_SIZE, Region.USE_PREF_SIZE);

        StackPane menu = new StackPane(box, title);
        StackPane.setAlignment(title, Pos.TOP_CENTER);
        StackPane.setMargin(title, new Insets(200, 0, 0, 0));

        stage.setTitle("Smart Sequence");
        stage.setScene(new Scene(menu, 900, 720));
        stage.setFullScreen(true);
        stage.show();
    }

    @Override
    public void start(Stage stage) {
        this.stage = stage;
        createStartPage();
        // gameOverPage();
    }

    public void gameOverPage() {

        Label teamLabel = new Label("Team");
        teamLabel.setFont(Font.font(pixel_font.getFamily(), 72));
        Label wonLabel = new Label("Won!");
        wonLabel.setFont(Font.font(pixel_font.getFamily(), 72));

        ImageView teamChip;
        if (winnerTeamCode != null && winnerTeamCode.equals("red")) {
            teamChip = Sprites.cutChip(0, 18, 1);
        } else {
            teamChip = Sprites.cutChip(192, 18, 1);
        }

        HBox gameOver = new HBox(40, teamLabel, teamChip, wonLabel);
        gameOver.setAlignment(Pos.CENTER);
        gameOver.setMaxSize(Region.USE_PREF_SIZE, Region.USE_PREF_SIZE);
        gameOver.setMouseTransparent(true);

        HBox.setMargin(teamChip, new Insets(10, 0, 0, 00));

        Canvas redCard = Sprites.cardSprite(4, 0, 70, 150);
        Canvas blueCard = Sprites.cardSprite(4, 4, 70, 150);

        redCard.setRotate(-90);
        blueCard.setRotate(-90);

        Group redWrapper = new Group(redCard);
        Group blueWrapper = new Group(blueCard);

        Label retryLabel = new Label("Replay");
        Label mainMenuLabel = new Label("Main Menu");

        retryLabel.setFont(Font.font(pixel_font.getFamily(), 24));
        mainMenuLabel.setFont(Font.font(pixel_font.getFamily(), 24));

        StackPane retryButton = new StackPane();
        StackPane mainMenuButton = new StackPane();

        retryButton.getChildren().add(blueWrapper);
        retryButton.getChildren().add(retryLabel);

        mainMenuButton.getChildren().add(redWrapper);
        mainMenuButton.getChildren().add(mainMenuLabel);

        retryButton.setOnMouseClicked(e -> {
            if (e.getClickCount() == 1) {
                startGame();
            }
        });
        retryButton.setOnMouseEntered(e -> {
            blueCard.setEffect(dullEffect);
        });
        retryButton.setOnMouseExited(e -> {
            blueCard.setEffect(null);
        });

        mainMenuButton.setOnMouseClicked(e -> {
            if (e.getClickCount() == 1) {
               createStartPage();
            }
        });
        mainMenuButton.setOnMouseEntered(e -> {
            redCard.setEffect(dullEffect);
        });
        mainMenuButton.setOnMouseExited(e -> {
            redCard.setEffect(null);
        });

        VBox vbox = new VBox(10, retryButton, mainMenuButton);
        vbox.setAlignment(Pos.CENTER);
        vbox.setMaxSize(Region.USE_PREF_SIZE, Region.USE_PREF_SIZE);

        StackPane page = new StackPane(vbox, gameOver);
        StackPane.setAlignment(gameOver, Pos.TOP_CENTER);
        StackPane.setMargin(gameOver, new Insets(200, 0, 0, 0));

        stage.setTitle("Smart Sequence");
        stage.setScene(new Scene(page, 900, 720));
        stage.setFullScreen(true);
        stage.show();

    }

    public void startGame() {

        board.createBoard();
        deck.generateDeck();
        players.clear();
        gameOver = false;
        iteration = 0;
        winnerTeamCode = null;

        for (int i = 0; i < 4; i++) {
            Player player = new Player(String.valueOf(i + 1), i % 2 == 0 ? Player.Team.BLUE : Player.Team.RED);
            players.add(player);

            for (int count = 0; count < 6; count++) {
                player.addCardToHand(deck.draw());
            }
        }

        for (Player.Team team : Player.Team.values()) {
            matches.put(team.toString(), 0);
        }

        root.setCenter(createBoardView(board, root));
        Scene primaryScene = new Scene(root, 1100, 920);
        stage.setTitle("Smart Sequence");
        stage.setScene(primaryScene);
        stage.setFullScreen(true);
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

    private void swapDeadCard(int idx) {
        if (!isCardDead(currentPlayer.getCard(idx)) || isMarkerPlaced || gameOver || deck.isDeckEmpty()) {
            return;
        }
        currentPlayer.removeCardFromHand(idx);
        currentPlayer.addCardToHand(deck.draw());
        isDeadCardSwapped = true;
        highlightCardInBoard(null);
        createHandView();
    }

    private boolean isCardDead(Card card) {
        GridPane grid = (GridPane) root.getCenter();
        String cardLabel = card.toString();
        int occupiedCount = 0;

        for (Node node : grid.getChildren()) {
            StackPane cell = (StackPane) node;
            Label label = (Label) cell.getChildren().get(0);

            if (cardLabel.equals(label.getText()) && cell.getChildren().size() > 2) {
                occupiedCount++;
            }
        }

        if (occupiedCount == 2) {
            return true;
        }
        return false;
    }

    private void nextTurn() {

        if (gameOver) {
            return;
        }

        int currentPlayerIdx = iteration % players.size();
        currentPlayer = getCurrentPlayer(currentPlayerIdx);

        lockedCard = null;
        lockedCardColIdx = -1;
        isCardDrawed = false;
        isMarkerPlaced = false;
        isDeadCardSwapped = false;
        highlightCardInBoard(null);

        createHandView();
        createDeckView();

        playerName.setText("Player Name : " + currentPlayer.getName());
        playerTeam.setText("Player Team : " + currentPlayer.getTeam().toString());

        startTurnTimer();
        iteration++;
    }

    private Player getCurrentPlayer(int currentPlayerIdx) {
        return players.get(currentPlayerIdx);
    }

    private void createDeckView() {
        // Label label = new Label(deck.isDeckEmpty() ? "Empty" : "Draw");
        StackPane cell = new StackPane();

        if (!deck.isDeckEmpty()) {
            if (currentPlayer.getTeam().toString().equals("RED")) {
                cell.getChildren().add(Sprites.cutDeck(48, 71, 1));
            } else {
                cell.getChildren().add(Sprites.cutDeck(49, 215, 1));
            }
        } else {
            cell.getChildren().add(Sprites.cutDeck(144, 356, 1));
        }

        cell.setOnMouseClicked(e -> {
            if (e.getClickCount() == 2 && isMarkerPlaced && !isCardDrawed && currentPlayer.getHand().size() < 6 && !deck.isDeckEmpty()) {
                isCardDrawed = true;
                // label.setText(deck.isDeckEmpty() ? "Empty" : "Draw");
                currentPlayer.addCardToHand(deck.draw());
                nextTurn();
            }
        });

        cell.setPrefSize(60, 70);
        cell.setMaxSize(60, 70);

        Label drawLabel = new Label(deck.isDeckEmpty() ? "Deck is Empty" : "Draw");
        drawLabel.setRotate(90);
        drawLabel.setFont(Font.font(pixel_font.getFamily(), 36));

        Group drawWrapper = new Group(drawLabel);
        HBox hbox = new HBox(0, cell, drawWrapper);
        hbox.setAlignment(Pos.CENTER);
        hbox.setTranslateX(60);

        // BorderPane.setAlignment(hbox, Pos.CENTER);
        root.setLeft(hbox);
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

    private void createHandView() {
        GridPane grid = new GridPane();
        grid.setVgap(4);
        // GridPane.setMargin(grid, new Insets(0, 100, 0, 0));
        grid.setAlignment(Pos.CENTER);

        int row = 0;
        for (Card card : currentPlayer.getHand()) {
            Label label = new Label(card.toString());
            StackPane stackPane = new StackPane(label);
            stackPane.setPrefSize(60, 70);
            // stackPane.setStyle("-fx-background-color: white; -fx-border-color: black;");
            stackPane.getChildren().add(Sprites.card(card, 1, false));

            stackPane.setOnMouseClicked(e -> {
                if (e.getClickCount() == 2 && !gameOver) {

                    if (lockedCard != null) {
                        for (Node node : grid.getChildren()) {
                            StackPane sp = (StackPane) node;
                            // sp.setStyle("-fx-background-color: white; -fx-border-color: black;");
                            sp.getChildren().set(1, Sprites.card(currentPlayer.getCard(GridPane.getRowIndex(sp)), 1, false));
                        }
                    }

                    lockedCard = card;
                    lockedCardColIdx = GridPane.getRowIndex(stackPane);
                    stackPane.getChildren().set(1, Sprites.card(currentPlayer.getCard(GridPane.getRowIndex(stackPane)), 1, true));
                    // stackPane.setStyle("-fx-background-color: white; -fx-border-color: black; -fx-border-width: 4;");
                    highlightCardInBoard(lockedCard);
                }
                if (e.getClickCount() == 3 && !isDeadCardSwapped) {
                    swapDeadCard(GridPane.getRowIndex(stackPane));
                }
            });

            grid.add(stackPane, 0, row++);
        }

        Label handLabel = new Label("Your Deck");
        handLabel.setRotate(-90);
        handLabel.setFont(Font.font(pixel_font.getFamily(), 36));

        Group labelWrapper = new Group(handLabel);

        HBox hbox = new HBox(0, labelWrapper, grid);
        hbox.setAlignment(Pos.CENTER);
        hbox.setTranslateX(-60);

        root.setRight(hbox);

    }

    private void highlightCardInBoard(Card target) {
        Node centerNode = root.getCenter();
        GridPane grid = (GridPane) centerNode;

        for (Node node : grid.getChildren()) {

            StackPane cell = (StackPane) node;
            Label label = (Label) cell.getChildren().get(0);

            boolean isFree = label.getText().equals("FREE");
            int r = GridPane.getRowIndex(cell);
            int c = GridPane.getColumnIndex(cell);
            String owner = board.getTeamCode(r, c);

            if (isFree) {
                continue;
            }

            // node.setStyle("-fx-background-color: white; -fx-border-color: black;");
            Canvas normalCard = Sprites.card(board.getCard(r, c), 1, false);

            if (owner != null) {
                normalCard.setEffect(dullEffect);
            }

            cell.getChildren().set(1, normalCard);

            if (target == null) {
                continue;
            }

            boolean empty = (owner == null);
            boolean isEqual = label.getText().equals(target.toString());
            Canvas highlightCard = Sprites.card(board.getCard(r, c), 1, true);

            if (isEqual && empty) {
                // cell.setStyle("-fx-background-color: white; -fx-border-color: black; -fx-border-width: 4;");
                cell.getChildren().set(1, highlightCard);
            } else if (target.isTwoEyed() && empty && !isFree) {
                // cell.setStyle("-fx-background-color: white; -fx-border-color: black; -fx-border-width: 4;");
                cell.getChildren().set(1, highlightCard);
            } else if (target.isOneEyed() && owner != null && !owner.equals(currentPlayer.getTeam().toString()) && !isInLine(r, c, owner)) {
                // cell.setStyle("-fx-background-color: white; -fx-border-color: black; -fx-border-width: 4;");
                cell.getChildren().set(1, highlightCard);
            }
        }
    }

    private void checkForMatch(int row, int col, String teamCode) {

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

        for (int top = col - 1; top >= 0 && isTeam(row, top, teamCode); top--) {
            topCount++;
        }

        for (int bottom = col + 1; bottom < 10 && isTeam(row, bottom, teamCode); bottom++) {
            bottomCount++;
        }
        score(topCount, bottomCount, teamCode);

        int a = 0;
        int b = 0;

        for (int i = 1; row - i >= 0 && col - i >= 0 && isTeam(row - i, col - i, teamCode); i++) {
            a++;
        }
        for (int i = 1; row + i < 10 && col + i < 10 && isTeam(row + i, col + i, teamCode); i++) {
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
        if (matches.getOrDefault(teamCode, 0) >= 2 && !gameOver) {
            gameOver = true;
            winnerTeamCode = currentPlayer.getTeam().toString();
            stopTurnTimer();
            // new Alert(Alert.AlertType.INFORMATION, teamCode + " team wins!").show();
            gameOverPage();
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
                if (card != null) {
                    cell.getChildren().add(Sprites.card(card, 1, false));
                } else {
                    cell.getChildren().add(Sprites.cardSprite(false, 0, 14, 1));
                }

                cell.setOnMouseClicked(e -> {
                    if (e.getClickCount() == 2 && lockedCard != null && !isMarkerPlaced && !gameOver) {

                        System.out.println("Board box cliced " + label);

                        // Color color = currentPlayer.getTeam() == Player.Team.RED ? Color.rgb(220, 40, 40, 0.5) : Color.rgb(40, 80, 220, 0.5);
                        // Circle chip = new Circle(20, color);
                        ImageView chip;

                        if (currentPlayer.getTeam() == Player.Team.RED) {
                            chip = Sprites.cutChip(0, 18, 1);
                        } else {
                            chip = Sprites.cutChip(192, 18, 1);
                        }

                        int rowIdx = GridPane.getRowIndex(cell);
                        int colIdx = GridPane.getColumnIndex(cell);
                        String teamCode = currentPlayer.getTeam().toString();
                        String owner = board.getTeamCode(rowIdx, colIdx);

                        boolean isJack = lockedCard.rank() == Card.Rank.JACK;
                        boolean twoEyed = isJack && (lockedCard.suit() == Card.Suit.CLUBS || lockedCard.suit() == Card.Suit.DIAMONDS);
                        boolean oneEyed = isJack && !twoEyed;

                        if (!board.isCorner(rowIdx, colIdx) && owner == null && card != null && card.toString().equals(lockedCard.toString())) {
                            System.out.println("match");

                            isMarkerPlaced = true;
                            chip.setId("chip");
                            cell.getChildren().add(chip);
                            board.markCell(rowIdx, colIdx, teamCode);
                            removeLockedCardFromDeck();
                            checkForMatch(rowIdx, colIdx, teamCode);

                        } else if (!board.isCorner(rowIdx, colIdx) && twoEyed && owner == null) {

                            isMarkerPlaced = true;
                            chip.setId("chip");
                            cell.getChildren().add(chip);
                            board.markCell(rowIdx, colIdx, teamCode);
                            removeLockedCardFromDeck();
                            checkForMatch(rowIdx, colIdx, teamCode);

                        } else if (!board.isCorner(rowIdx, colIdx) && oneEyed) {
                            if (owner != null && !owner.equals(teamCode) && !isInLine(rowIdx, colIdx, owner)) {
                                cell.getChildren().removeIf(node -> "chip".equals(node.getId()));
                                board.markCell(rowIdx, colIdx, null);
                                removeLockedCardFromDeck();
                                isMarkerPlaced = true;
                            }
                        }

                        if (isMarkerPlaced && deck.isDeckEmpty() && !gameOver) {
                            nextTurn();
                        }
                    }
                });

                cell.setPrefSize(48, 64);
                // cell.setStyle("-fx-background-color: white; -fx-border-color: black;");
                grid.add(cell, col, row);

            }

        }
        return grid;
    }

    private boolean isInLine(int row, int col, String teamCode) {
        int[][] directions = {{0, 1}, {1, 0}, {1, 1}, {1, -1}};

        for (int[] d : directions) {
            int total = 1;
            for (int sign : new int[]{1, -1}) {
                int r = row + d[0] * sign;
                int c = col + d[1] * sign;

                while (r >= 0 && r < 10 && c >= 0 && c < 10 && isTeam(r, c, teamCode)) {
                    total++;
                    r += sign * d[0];
                    c += sign * d[1];
                }
            }

            if (total >= 5) {
                return true;
            }
        }
        return false;
    }

    private void removeLockedCardFromDeck() {
        currentPlayer.removeCardFromHand(lockedCardColIdx);
        createHandView();
        lockedCard = null;
        highlightCardInBoard(null);
    }

    public static void main(String[] args) {
        launch();
    }

}
