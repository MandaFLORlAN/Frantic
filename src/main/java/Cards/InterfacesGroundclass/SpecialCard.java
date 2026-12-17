package Cards.InterfacesGroundclass;

import Game.Game;
import Game.GameState;
import Players.Player;

public interface SpecialCard {
    void executeSpecialFunction(Player executor, Game game, GameState gs);
}
