package com.sequence;

import java.util.ArrayList;
import java.util.List;

public class Player {

    public enum Team{
        RED, BLUE
    }

    private final String name;
    private final Team team;
    private final List<Card> hand = new ArrayList<>();

    Player(String name, Team team){
        this.name = name;
        this.team = team;
    }

    public void addCardToHand(Card card){
        hand.add(card);
    }

    public String getName(){
        return name;
    }

    public Team getTeam(){
        return team;
    }

    public List<Card> getHand(){
        return hand;
    }

    public void removeCardFromHand(int idx){
        hand.remove(idx);
    }

    public void removeCardFromHand(Card card){
        hand.remove(card);
    }

    public Card getCard(int idx){
        return hand.get(idx);
    }

}
