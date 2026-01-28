package logic;

import java.util.ArrayList;
import java.util.Arrays;

public class UnitDeck {
    private ArrayList<CardCounter> cardsInDeck;
    private String deckName;

    public UnitDeck(String deckName){
        this.cardsInDeck = new ArrayList<>();
        setDeckName(deckName);
    }

    public ArrayList<CardCounter> getCardsInDeck() {
        return cardsInDeck;
    }

    public void setCardsInDeck(ArrayList<CardCounter> cardsInDeck) {
        this.cardsInDeck = cardsInDeck;
    }

    public String getDeckName() {
        return deckName;
    }

    public void setDeckName(String deckName) {
        if(deckName == null || deckName.trim().isEmpty()){
            this.deckName = "Untitled Deck";
        } else {
            this.deckName = deckName;
        }
    }

    public void addCard(UnitCard newCard, int count){
        if(count <= 0 || newCard == null){
            return;
        }

        for(CardCounter cc : cardsInDeck){
            if(cc.getCard().equals(newCard)){
                cc.setCount(cc.getCount() + count);
                return;
            }
        }
        cardsInDeck.add(new CardCounter(newCard, count));
    }

    public void removeCard(UnitCard toRemove, int count){
        if(count <= 0 || toRemove == null){
            return;
        }

        for(int i = 0; i < cardsInDeck.size(); i++){
            CardCounter cc = getCardsInDeck().get(i);

            if(cc.getCard().equals(toRemove)){
                cc.setCount(cc.getCount() - count);
                if(cc.getCount() <= 0){
                    cardsInDeck.remove(i);
                }
            }
        }
    }

    public int cardCount(){
        int sum = 0;

        for(CardCounter cc: cardsInDeck){
            sum += cc.getCount();
        }
        return sum;
    }

    public boolean existsInDeck(UnitCard card){
        if(card == null ){
            return false;
        }
        for(CardCounter cc : cardsInDeck){
            if(cc.getCard().equals(card) && cc.getCount() >= 1){
                return true;
            }
        }
        return false;
    }

    public boolean equals(UnitDeck other){
        return this.deckName.equals(other.deckName);
    }
}


