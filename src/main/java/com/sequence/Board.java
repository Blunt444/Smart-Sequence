package com.sequence;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Board {

    private Card[][] board = new Card[10][10];
    private String[][] cellStatus = new String[10][10];

    public void createBoard() {
        List<Card> cards = createCards();
        int pointer = 0;
        cellStatus = new String[10][10];

        for (int row = 0; row < 10; row++) {
            for (int col = 0; col < 10; col++) {
                if (isCorner(row, col)) {
                    continue;
                }
                board[row][col] = cards.get(pointer++);
            }
        }
    }

    public Card getCard(int row, int col) {
        return board[row][col];
    }

    public Card[][] getAllCards(){
        return board;
    }

    public boolean isCorner(int row, int col) {
        return (row == 0 || row == 9) && (col == 0 || col == 9);
    }

    public void markCell(int row, int col, String teamCode) {
        cellStatus[row][col] = teamCode;
    }

    public String getTeamCode(int row, int col){
        return cellStatus[row][col];
    }

    public List<Card> createCards() {

        List<Card> cards = new ArrayList<>();

        for (int copy = 0; copy < 2; copy++) {
            for (Card.Suit suit : Card.Suit.values()) {
                for (Card.Rank rank : Card.Rank.values()) {
                    if (rank == Card.Rank.JACK) {
                        continue;
                    }
                    cards.add(new Card(rank, suit));
                }
            }
        }

        Collections.shuffle(cards);

        return cards;
    }
}
