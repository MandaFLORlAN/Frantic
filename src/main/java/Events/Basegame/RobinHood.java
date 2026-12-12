/*
package Events.Basegame;


import Cards.InterfacesGroundclass.Card;
import Connector.Connector;
import Events.BaseEvent;
import Game.GameState;

import java.util.List;

public class RobinHood extends BaseEvent {
    @Override
    public void executeEvent(Connector connector, String executor, GameState gameState) {
        List<String> order = super.playersInOrders(connector, executor);
        String maxCardPlayer = super.sortPlayerInOrder(super.playersWithMostCards(gameState), order ).getFirst();
        String minCardPlayer = super.sortPlayerInOrder(super.playersWithLeastCards(gameState), order ).getFirst();
        List<Card> minCards = connector.getAllCardsOfPlayer(minCardPlayer).stream().toList();
        List<Card> maxCards = connector.getAllCardsOfPlayer(maxCardPlayer).stream().toList();
        connector.transferCardFromPlayerToPlayer(minCards, minCardPlayer, maxCardPlayer);
        connector.transferCardFromPlayerToPlayer(maxCards, maxCardPlayer, minCardPlayer);
    }
}
*/
