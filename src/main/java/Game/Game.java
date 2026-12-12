package Game;

import Cards.InterfacesGroundclass.Card;
import Players.Player;
import Repository.CardDatabase;

import java.util.*;

public class Game {
    private final List<Player> players;
    private List<Card> pile;
    private final List<Card> playedCards = new ArrayList<>();
    private Card lastPlayedCard = null;
    private Player currentPlayer;

    private int startCards;

    public Game(List<Player> players, int startCards) {
        this.players = players;
        this.startCards = startCards;
    }

    public List<Player> startGame() {
        this.pile = CardDatabase.getShuffledCards();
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
                notifyplayers(currentPlayer.getName() + " drew a card");
                currentPlayer.addCard(getNextCard());
            } else {
                notifyplayers(currentPlayer.getName() + " played " + move.getName());
                this.lastPlayedCard = move;
                currentPlayer.removeCard(move);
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
                    if (p.getCards().isEmpty()) {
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

    private void notifyplayers(String message) {
        for (Player p : players) {
            p.updateGameActions(message);
        }
    }

    private void updateGamestateToAll() {
        //TODO try if keeping map and updating each move is faster
        Map<String, Integer> cardsPerPlayer = new HashMap<>();
        for (Player p : players) {
            cardsPerPlayer.put(p.getName(), p.getCards().size());
        }
        GameState gs = new GameState(this.lastPlayedCard, cardsPerPlayer);
        for (Player p : players) {
            p.updateGamestate(gs);
        }
    }

}
