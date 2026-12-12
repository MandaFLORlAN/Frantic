package OverallTest;

import Game.Game;
import Players.Player;
import Players.RandomBot;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertFalse;


public class ErrorTest {
    @Test
    public void errorTest() {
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
        Assertions.assertFalse(errors);
    }
}
