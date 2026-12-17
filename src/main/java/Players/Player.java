package Players;

import Cards.InterfacesGroundclass.Card;
import Enums.Color;
import Enums.FantasticOptions;
import Game.GameState;

import java.util.List;

public interface Player {
    //basic Gameloop
    void updateGamestate(GameState gameState);
    void updateGameActions(String Message);
    void addCard(Card card);
    void addCard(Card card, String message);
    void removeCard(Card card);
    Card getMove();
    void clearCards();
    String getName();
    List<Card> getCards();
    //for special Cards
    boolean wantToUseEffect();
    FantasticOptions fantasticWish();
    Color wishColor();
    List<String> getTargets(String message, int numberOfTargets);
    List<Card> getCardsToGiveAway(int numberOfCards);
    Card drawRandomCard();
    boolean wantToBlock(Card attackCard);
    List<Card> choseCards(List<Card> cards, int numberOfCards);
}
