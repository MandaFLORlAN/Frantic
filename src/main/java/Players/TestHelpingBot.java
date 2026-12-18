package Players;

import Cards.InterfacesGroundclass.Card;
import Enums.Color;
import Enums.FantasticOptions;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Random;

public class TestHelpingBot extends RandomBot {

    private int[] moves;
    private int index = -1;
    public List<String> console = new ArrayList<>();

    private int moveNum(int max) {
        index = (index + 1) % moves.length;
        return moves[index] % max;
    }

    public TestHelpingBot(String playerName, int[] moves) {
        super(playerName);
        this.moves = moves;
    }

    @Override
    public void updateGameActions(String message) {
        console.add(message);
    }

    @Override
    public Card getMove() {
        List<Card> playableCards = new ArrayList<>();
        for (Card card : cards) {
            if (card.isPlayable(this.gameState, this)) {
                playableCards.add(card);
            }
        }
        if (playableCards.isEmpty()) {
            return null;
        }
        return playableCards.get(moveNum(playableCards.size()));
    }

    @Override
    public FantasticOptions fantasticWish() {
        return FantasticOptions.values()[this.moveNum(FantasticOptions.values().length)];
    }

    @Override
    public Color wishColor() {
        return Color.values()[this.moveNum(Color.values().length)];
    }
}
