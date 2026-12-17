package Game;

import Cards.InterfacesGroundclass.BasicWishcard;
import Cards.InterfacesGroundclass.Card;
import Cards.InterfacesGroundclass.WishCard;
import Cards.Wishcards.Fantastic;
import Enums.Color;
import Events.Event;
import Players.Player;
import Repository.CardDatabase;

import java.util.*;

public class Game {
    private final List<Player> players;
    private List<Card> pile;
    private final List<Card> playedCards = new ArrayList<>();
    private List<Event> eventPile;
    private final List<Event> playedEvents = new ArrayList<>();
    private Card lastPlayedCard = null;
    private Player currentPlayer;

    private int startCards;

    public Game(List<Player> players, int startCards) {
        this.players = players;
        this.startCards = startCards;
    }

    //Basic game functions
    public List<Player> startGame() {
        this.pile = CardDatabase.getShuffledCards();
        this.eventPile = CardDatabase.getShuffledEvents();
        for (Player player : players) {
            for (int i = 0; i < startCards; i++) {
                player.addCard(pile.removeFirst());
            }
        }
        this.lastPlayedCard = pile.removeFirst();
        this.playedCards.add(lastPlayedCard);
        this.currentPlayer = players.getFirst();
        updateGamestateToAll();
        return gameLoop();
    }

    private List<Player> gameLoop() {
        do {
            Card move = currentPlayer.getMove();
            if (move == null) {
                tellAllPlayers(currentPlayer.getName() + " drew a card");
                currentPlayer.addCard(getNextCard());
            } else {
                this.lastPlayedCard = move;
                handleSpecialCard(move);
                currentPlayer.removeCard(move);
                tellAllPlayers(currentPlayer.getName() + " played " + move);
            }
            currentPlayer = players.get((players.indexOf(currentPlayer) + 1) % players.size());
            updateGamestateToAll();
        }
        while (checkGameOver() == null);
        return checkGameOver();
    }

    private List<Player> checkGameOver() {
        for (Player p : players) {
            if (p.getCards().isEmpty()) {
                List<Player> winners = new ArrayList<>();
                for (Player w : players) {
                    if (w.getCards().isEmpty()) {
                        winners.add(w);
                    }
                }
                return winners;
            }
        }
        return null;
    }

    private Card getNextCard() {
        if (pile.isEmpty()) {
            this.pile = CardDatabase.getShuffledCards();
        }
        return pile.removeFirst();
    }

    //Specialcard Functions
    private void handleSpecialCard(Card move) {
        if (move instanceof BasicWishcard) {
            ((BasicWishcard) move).executeWish(currentPlayer);
        } else if (move instanceof Fantastic) {
            ((Fantastic) move).executeFantasticWish(currentPlayer);
        }
    }

    //EventFunctions
    public void startEvent(Player executor) {
        if (eventPile.isEmpty()){
            eventPile = CardDatabase.getShuffledEvents();
        }
        Event event = eventPile.getFirst();
        event.executeEvent(this, executor, getCurrentGamestate());
    }

    //Player Interaction
    public void tellAllPlayers(String message) {
        for (Player p : players) {
            p.updateGameActions(message);
        }
    }

    private void updateGamestateToAll() {
        GameState gs = getCurrentGamestate();
        for (Player p : players) {
            p.updateGamestate(gs);
        }
    }

    private GameState getCurrentGamestate() {
        //TODO try if keeping map and updating each move is faster
        //TODO deffinitiv umschribä
        Map<String, Integer> cardsPerPlayer = new HashMap<>();
        for (Player p : players) {
            cardsPerPlayer.put(p.getName(), p.getCards().size());
        }
        return new GameState(this.lastPlayedCard, cardsPerPlayer);
    }
}
