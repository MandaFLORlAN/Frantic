package Game.Controllers;

import Game.Game;
import Players.Player;
import Players.RandomBot;

import java.util.ArrayList;
import java.util.List;

public class AI100_000Games {
    public static void main(String[] args) {
        boolean errors = false;
        List<Player> players = new ArrayList<>();
        players.add(new RandomBot("Bot1"));
        players.add(new RandomBot("Bot2"));
        players.add(new RandomBot("Bot3"));
        players.add(new RandomBot("Bot3"));
        try {
            for (int i = 0; i < 100_000; i++) {
                Game game = new Game(players, 5);
                game.startGame();
            }
        } catch (Exception e) {
            errors = true;
        }
    }
}
