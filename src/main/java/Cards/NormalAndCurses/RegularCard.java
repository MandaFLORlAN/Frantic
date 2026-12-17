package Cards.NormalAndCurses;

import Cards.InterfacesGroundclass.Card;
import Enums.Color;
import Game.GameState;
import Players.Player;

public class RegularCard extends Card {
    public RegularCard(int number, Color color) {
        super(color.toString()+": "+ number
            , number, number, color);
    }
    @Override
    public boolean isPlayable(GameState gs, Player executor) {
        if (gs.lastCard().getNumber() == this.number) return true;
        if (gs.lastCard().getColor() == this.color) return true;
        return false;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj.getClass() == this.getClass()) {
            return this.number == ((RegularCard) obj).number && this.color == ((RegularCard) obj).color;
        }
        return false;
    }
}
