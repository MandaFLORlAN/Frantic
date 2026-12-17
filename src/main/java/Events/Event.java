package Events;

import Game.Game;
import Game.GameState;
import Players.Player;

public interface Event {
    void executeEvent(Game game, Player executor, GameState gameState);
}
