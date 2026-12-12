package Game.Controllers;

import Game.Game;
import Players.HumanPlayer;
import Players.Player;
import Players.RandomBot;

import java.util.ArrayList;
import java.util.List;

public class HumanVSAiController {
    public static void main(String[] args) {
        List<Player> players = new ArrayList<>();
        players.add(new HumanPlayer("Mandala"));
        players.add(new RandomBot("Bot1"));
        players.add(new RandomBot("Bot2"));
        players.add(new RandomBot("Bot3"));

        Game game = new Game(players, 3);

        List<Player> winners = game.startGame();
        for (Player w : winners) {
            System.out.println(w.getName() + " has WONNN!!!");
        }

    }
}
