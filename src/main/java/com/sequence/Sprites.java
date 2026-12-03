package com.sequence;

import javafx.geometry.Rectangle2D;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class Sprites {

    private static final Image cards = new Image(Sprites.class.getResource("images/cards.png").toExternalForm());
    private static final Image highlightCards = new Image(Sprites.class.getResource("images/highlight.png").toExternalForm());
    private static final Image deck = new Image(Sprites.class.getResource("images/deck.png").toExternalForm());
    private static final Image chips = new Image(Sprites.class.getResource("images/chip.png").toExternalForm());

    private static int w = 48;
    private static int h = 64;
    private static final int rows = (int) (cards.getHeight() / h);

    public static Canvas cardSprite(boolean highlight, int row, int col, int scale) {

        double dstW = w * scale;
        double dstH = h * scale;

        Canvas canvas = new Canvas(dstW, dstH);
        GraphicsContext gc = canvas.getGraphicsContext2D();
        gc.setImageSmoothing(false);
        gc.drawImage(highlight ? highlightCards : cards, col * (highlight ? 96 : w), row * (highlight ? 128 : h), (highlight ? 96 : w), (highlight ? 128 : h), 0, 0, dstW, dstH);

        return canvas;
    }

    public static Canvas cardSprite(int row, int col, int width, int height) {

        Canvas canvas = new Canvas(width, height);
        GraphicsContext gc = canvas.getGraphicsContext2D();
        gc.setImageSmoothing(false);
        gc.drawImage(cards,
                col * w, row * h, w, h,
                0, 0, width, height);
        return canvas;
    }

    public static Canvas card(Card card, int scale, boolean highlight) {
        int row = card.suit().ordinal();
        int col = card.rank().ordinal();

        return cardSprite(highlight, row, col, scale);
    }

    public static ImageView cutDeck(int x, int y, int scale) {
        int dw = 49;
        int dh = 73;
        ImageView view = new ImageView(deck);
        view.setViewport(new Rectangle2D(x, y, dw, dh));
        view.setFitHeight(dh * scale);
        view.setFitWidth(dw * scale);
        view.setSmooth(false);

        return view;
    }

    public static ImageView cutChip(int x, int y, int scale) {
        int cw = 32;
        int ch = 30;
        ImageView view = new ImageView(chips);
        view.setViewport(new Rectangle2D(x, y, cw, ch));
        view.setFitWidth(cw * scale);
        view.setFitHeight(ch * scale);

        return view;
    }

    // public static ImageView back(int variant, int scale) {
    //     return sprite(rows - 2, variant, scale);
    // }
}
