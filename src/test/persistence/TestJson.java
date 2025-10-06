package persistence;

import model.Game;
import model.Player;
import model.gameobject.PlayerObject;

import static org.junit.jupiter.api.Assertions.*;

public class TestJson {
    // Referenced: JsonSerializationDemo project

    protected void checkGame(boolean isOver, boolean gameCompleted, Player player,
    PlayerObject playerObj, int level, boolean isBeatTutorial, Game game) {
        assertEquals(isOver, game.getIsOver());
        assertEquals(level, game.getLevel());
        assertEquals(gameCompleted, game.getGameCompleted());
        assertEquals(playerObj.getPosX(), game.getPlayer().getPlayerObject().getPosX());
        assertEquals(player.getHealth(), game.getPlayer().getHealth());
    }

    protected void checkPlayer(int posX, int posY, int health, 
    int numBomb, int attack, boolean isThrowStraight, Player player) {
        assertEquals(posX, player.getPlayerObject().getPosX());
        assertEquals(posY, player.getPlayerObject().getPosY());
        assertEquals(health, player.getHealth());
        assertEquals(numBomb, player.getNumBomb());
        assertEquals(attack, player.getAttack());
        assertEquals(isThrowStraight, player.getIsThrowStraight());
    }
}
