/*
package Cards.InterfacesGroundclass;

import Connector.Connector;
import Enums.Color;
import Game.GameState;
import Players.Player;

public abstract class BasicWishcard extends BasicAttackCard implements WishCard, SpecialCard{
    public BasicWishcard(String name, int number, Color color) {
        super(name, number, color);
    }

    protected void ExecuteWish(String executorName, Connector connector) {
        Color color = connector.getPlayerColorWish(executorName);
        connector.wishUpdate(executorName, color);
    }

    protected boolean wantExecute(String executorName, Connector connector) {
        return connector.checkIfPlayerWantEffect(executorName);
    }

    @Override
    public boolean isPlayable(GameState gs, Player executor) {
        return true;
    }
}
*/
