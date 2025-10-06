package persistence;

import model.Game;
import model.Player;
import model.achievements.BeatTutorial;
import model.gameobject.PlayerObject;
import model.gameobject.items.Gloves;
import model.gameobject.items.Sword;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

class TestJsonReader extends TestJson {
    // Referenced: JsonSerializationDemo project

    @Test
    void testReaderNonExistentFile() {
        JsonReader reader = new JsonReader("./data/noSuchFile.json");
        try {
            Game game = reader.read();
            fail("IOException expected");
        } catch (IOException e) {
            // pass
        }
    }

    @Test
    void testReaderGeneralGame() {
        JsonReader reader = new JsonReader("./data/testReaderGeneralGame.json");
        try {
            Game game = reader.read();
            Player player = game.getPlayer();
            PlayerObject playerObj = player.getPlayerObject();

            checkGame(false, false, player, playerObj, 1, true, game);
            checkPlayer(10, 10, 10, 2, 10, false, player);
            assertTrue(game.containsAchievement(new BeatTutorial()));
            assertTrue(game.containsItem(new Gloves(0, 0)));
            assertTrue(game.containsItem(new Sword(10, 10)));
            assertTrue(player.containsItem(new Sword(10, 10)));
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }
}
