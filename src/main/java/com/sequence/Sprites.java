package com.sequence;

import javafx.geometry.Rectangle2D;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class Sprites {

    private static final Image cards = new Image(Sprites.class.getResource("images/opersze-cards-full.png").toExternalForm());
    private static final Image deck = new Image(Sprites.class.getResource("images/deck.png").toExternalForm());
    private static int w = 55;
    private static int h = 77;
    private static final int rows = (int) (cards.getHeight() / h);

    private static ImageView cardSprite(int row, int col, int variant, int scale) {
        ImageView view = new ImageView(cards);
        view.setViewport(new Rectangle2D(col * w * variant, row * h * variant, w, h));
        view.setFitWidth(w * scale);
        view.setFitHeight(h * scale);
        view.setSmooth(false);
        return view;
    }

    public static ImageView card(Card card, int variant, int scale) {
        int row = card.suit().ordinal();
        int col = card.rank().ordinal();

        return cardSprite(row, col, variant, scale);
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

    // public static ImageView back(int variant, int scale) {
    //     return sprite(rows - 2, variant, scale);
    // }
}
