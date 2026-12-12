package Events.Basegame;

import Connector.Connector;
import Events.PointBasedEvent;
import Game.GameState;

/*public class DoomsDay extends PointBasedEvent {
    @Override
    public void executeEvent(Connector connector, String executor, GameState gameState) {
        if (connector instanceof PointBasedConnector pointConnector) {
            for (String playerName : connector.getAllPlayerNames()) {
                pointConnector.discardCards(playerName, connector.getAllCardsOfPlayer(playerName).stream().toList());
                pointConnector.addPointsToPlayer(playerName, 50);
            }
        }
    }
}*/
