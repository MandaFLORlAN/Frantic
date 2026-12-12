package Cards.InterfacesGroundclass;

import Enums.Color;
import Game.GameState;
import Players.Player;
import Repository.CardDatabase;

import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

public abstract class Card {
    protected String name;
    protected int number;
    protected Color color;
    protected int value;

    public Card(String name, int number, int value, Color color) {
        this.name = name;
        this.number = number;
        this.value = value;
        this.color = color;
    }

    public boolean isPlayable(GameState gs, Player Executor) {
        return false;
    }

    public String getName() {
        return name;
    }

    public int getNumber() {
        return number;
    }

    public Color getColor() {
        return color;
    }

    public int getValue() {
        return value;
    }


    //TODO override equals in the classes

    @Override
    public String toString() {
        return name;
    }
}
