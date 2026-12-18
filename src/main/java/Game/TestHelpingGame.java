package Game;

import Cards.InterfacesGroundclass.Card;
import Players.Player;
import Repository.CardDatabase;

import java.util.List;

public class TestHelpingGame extends Game{
    public TestHelpingGame(List<Player> players, int startCards) {
        super(players, startCards);
    }

    @Override
    protected Card getNextCard() {
        if (pile== null || pile.isEmpty()) {
            this.pile = CardDatabase.getPseuorandomShuffle();
        }
        return pile.removeFirst();
    }
}
