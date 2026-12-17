package Cards.InterfacesGroundclass;

import Enums.Color;
import Game.GameState;
import Players.Player;

public abstract class BasicWishcard extends BasicAttackCard implements WishCard, SpecialCard{
    public BasicWishcard(String name, int number, Color color) {
        super(name, number, color);
    }

    public void executeWish(Player executor) {
        this.color = executor.wishColor();
    }

    @Override
    public void reset() {
        this.color = null;
    }

    @Override
    public boolean isPlayable(GameState gs, Player executor) {
        return true;
    }

    @Override
    public String toString() {
        if (color != null) return name + ": " + this.color;
        return name;
    }
}

