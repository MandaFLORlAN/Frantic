package TestHelper;


import Cards.InterfacesGroundclass.Card;
import Cards.NormalAndCurses.RegularCard;
import Cards.Wishcards.Fantastic;
import Enums.Color;
import Enums.FantasticOptions;
import Game.GameState;
import Players.Player;
import Players.TestHelpingBot;
import Repository.CardDatabase;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TestCaseProvider {
    private static Map<String, Integer> getExampleCardMap() {
        Map<String, Integer> cards = new HashMap<>();
        cards.put("Player:1", 5);
        cards.put("Player:2", 6);
        cards.put("Player:3", 7);
        return cards;
    }

    public static List<Player> testPlayers() {
        List<Player> players = new ArrayList<>();

        players.add(hasAll());
        players.add(threeCards());
        players.add(fiveCards());
        players.add(tenCards());

        return players;
    }

    public static Player hasAll() {
        Player hasAll = new TestHelpingBot("hasAll", new int[]{42,13,2,78,5});
        for (Card c : CardDatabase.getAllCardsOnce()) {
            hasAll.addCard(c);
        }
        return hasAll;
    }

    public static Player threeCards() {
        Player threeCards = new TestHelpingBot("threeCards", new int[]{8,4,8,5,1});
        threeCards.addCard(new RegularCard(1, Color.BLUE));
        threeCards.addCard(new RegularCard(7, Color.GREEN));
        threeCards.addCard(new Fantastic());
        return threeCards;
    }

    public static Player fiveCards() {
        Player fiveCards = new TestHelpingBot("fiveCards", new int[]{14,3,8,12});
        fiveCards.addCard(new RegularCard(1, Color.BLUE));
        fiveCards.addCard(new RegularCard(1, Color.BLUE));
        fiveCards.addCard(new RegularCard(1, Color.BLUE));
        fiveCards.addCard(new RegularCard(1, Color.BLUE));
        fiveCards.addCard(new RegularCard(7, Color.GREEN));
        return fiveCards;
    }

    public static Player tenCards () {
        Player tenCards = new TestHelpingBot("tenCards", new int[]{7,5,64,4,1});
        tenCards.addCard(new RegularCard(1, Color.GREEN));
        tenCards.addCard(new RegularCard(1, Color.BLUE));
        tenCards.addCard(new RegularCard(1, Color.YELLOW));
        tenCards.addCard(new RegularCard(1, Color.BLUE));
        tenCards.addCard(new RegularCard(7, Color.GREEN));
        tenCards.addCard(new RegularCard(1, Color.PURPLE));
        tenCards.addCard(new RegularCard(1, Color.BLUE));
        tenCards.addCard(new RegularCard(1, Color.YELLOW));
        tenCards.addCard(new RegularCard(1, Color.BLUE));
        tenCards.addCard(new RegularCard(7, Color.GREEN));
        return tenCards;
    }

    private static Map<String, Integer> getPlayerCardsMap() {
        Map<String, Integer> cardsPerPlayer = new HashMap<>();
        List<Player> players = testPlayers();
        for (Player p : players) {
            cardsPerPlayer.put(p.getName(), p.getCards().size());
        }
        return cardsPerPlayer;
    }

    public static GameState getRedFiveState() {
        return new GameState(new RegularCard(5, Color.RED), getPlayerCardsMap());
    }

    public static GameState getGreenEightState() {
        return new GameState(new RegularCard(8, Color.GREEN), getPlayerCardsMap());
    }

    public static GameState getNullState() {
        Fantastic c = new Fantastic();
        c.setFantasticwish(FantasticOptions.THREE);
        return new GameState(c, getPlayerCardsMap());
    }

    public static GameState getZeroState() {
        Fantastic c = new Fantastic();
        c.setFantasticwish(FantasticOptions.BLUE);
        return new GameState(c, getPlayerCardsMap());
    }

}
