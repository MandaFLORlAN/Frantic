package OverallTest;


import Game.*;
import Players.Player;
import Players.TestHelpingBot;
import TestHelper.TestCaseProvider;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;


public class GameTest {
    @Test
    public void overallTest() {//has to be reworked periodicly when players change
        List<Player> players = new ArrayList<>();
        TestHelpingBot threecard = (TestHelpingBot) TestCaseProvider.threeCards();
        players.add(threecard);
        players.add(TestCaseProvider.fiveCards());
        players.add(TestCaseProvider.tenCards());
        players.add(TestCaseProvider.hasAll());
        Game game = new TestHelpingGame(players, 9);
        game.startGame();

        assertEquals(69, threecard.console.size());
        assertEquals("threeCards played GREEN: 7", threecard.console.get(0));
        assertEquals("tenCards drew a card", threecard.console.get(42));
        assertEquals("threeCards played BLUE: 7", threecard.console.getLast());
    }

}
