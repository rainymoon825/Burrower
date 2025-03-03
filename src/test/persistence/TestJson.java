package persistence;

import model.Game;
import model.gameobject.Player;

import static org.junit.jupiter.api.Assertions.*;

public class TestJson {
    // Referenced: JsonSerializationDemo project

    protected void checkGame(boolean isOver, boolean gameCompleted, 
    Player player, int level, boolean isBeatTutorial, Game game) {
        assertEquals(isOver, game.getIsOver());
        assertEquals(level, game.getLevel());
        assertEquals(gameCompleted, game.getGameCompleted());
        assertEquals(player.getPosX(), game.getPlayer().getPosX());
        assertEquals(player.getHealth(), game.getPlayer().getHealth());
    }

    protected void checkPlayer(int posX, int posY, int health, 
    int numBomb, int attack, boolean isThrowStraight, Player player) {
        assertEquals(posX, player.getPosX());
        assertEquals(posY, player.getPosY());
        assertEquals(health, player.getHealth());
        assertEquals(numBomb, player.getNumBomb());
        assertEquals(attack, player.getAttack());
        assertEquals(isThrowStraight, player.getIsThrowStraight());
    }
}
