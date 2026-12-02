package com.sequence;

public record Card(Rank rank, Suit suit) {

    public enum Suit {
        HEARTS("♥"), DIAMONDS("♦"), CLUBS("♣"), SPADES("♠");

        private final String symbol;

        Suit(String symbol) {
            this.symbol = symbol;
        }
    }

    public enum Rank {
        ACE("A"), TWO("2"), THREE("3"), FOUR("4"), FIVE("5"), SIX("6"), SEVEN("7"),
        EIGHT("8"), NINE("9"), TEN("10"), JACK("J"), QUEEN("Q"), KING("K");

        private final String label;

        Rank(String label) {
            this.label = label;
        }
    }

    public boolean isRed() {
        return suit == Suit.HEARTS || suit == Suit.DIAMONDS;
    }

    public boolean isTwoEyed(){
        return rank == Rank.JACK && (suit == Suit.DIAMONDS || suit == Suit.CLUBS);
    }

    public boolean isOneEyed(){
        return rank == Rank.JACK && (suit == Suit.HEARTS || suit == Suit.SPADES);
    }

    @Override
    public String toString() {
        return rank.label + suit.symbol;
    }
}
