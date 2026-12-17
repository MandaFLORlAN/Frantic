package Cards.NormalAndCurses;

import Cards.InterfacesGroundclass.Card;
import Cards.InterfacesGroundclass.SpecialCard;
import Game.Game;
import Game.GameState;
import Players.Player;

public class BlackCard extends Card implements SpecialCard {
    public BlackCard(int number) {
        super("Black" + ": " + number, number, number, null);
    }

    @Override
    public boolean isPlayable(GameState gs, Player executor) {
        return gs.lastCard().getNumber() == this.getNumber();
    }


    @Override
    public void executeSpecialFunction(Player executor, Game game, GameState gs) {
        game.startEvent(executor);
    }
}

