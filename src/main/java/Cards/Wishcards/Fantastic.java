package Cards.Wishcards;

import Cards.InterfacesGroundclass.Card;
import Cards.InterfacesGroundclass.WishCard;
import Cards.NormalAndCurses.RegularCard;
import Enums.Color;
import Enums.FantasticOptions;
import Game.GameState;
import Players.Player;

public class Fantastic extends Card implements WishCard{

    public Fantastic() {
        super("Fantastic", 0, 7, null);
    }

    public void setNumber(int number) {
        this.number = number;
        this.name += ": " + number;
    }

    public void executeFantasticWish(Player executor) {
        FantasticOptions wish = executor.fantasticWish();
        setFantasticwish(wish);
    }

    public void setFantasticwish(FantasticOptions wish) {
        //disconnected to make testing easyer
        switch (wish) {
            case ONE -> this.number = 1;
            case TWO -> this.number = 2;
            case THREE -> this.number = 3;
            case FOUR -> this.number = 4;
            case FIVE -> this.number = 5;
            case SIX -> this.number = 6;
            case SEVEN -> this.number = 7;
            case EIGHT -> this.number = 8;
            case NINE -> this.number = 9;
            case TEN -> this.number = 10;
            case BLUE -> this.color = Color.BLUE;
            case RED -> this.color = Color.RED;
            case GREEN -> this.color = Color.GREEN;
            case YELLOW -> this.color = Color.YELLOW;
            case PURPLE -> this.color = Color.PURPLE;
        }
    }
    @Override
    public void reset() {
        this.color = null;
        this.number = 0;
    }

    @Override
    public boolean isPlayable(GameState gs, Player executor) {
        return true;
    }

    @Override
    public String toString() {
        if (color != null) return name + ": " + this.color;
        else if (this.number != 0) return name + ": " + this.number;
        return name;
    }

    @Override
    public boolean equals(Object obj) {
        return obj.getClass() == this.getClass();
    }
}
