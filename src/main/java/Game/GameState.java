package Game;

import Cards.InterfacesGroundclass.Card;

import java.util.Map;

public record GameState (Card lastCard, Map<String, Integer> cardsPerPlayer) {}
