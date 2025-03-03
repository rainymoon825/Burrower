package persistence;

import model.Game;
import model.gameobject.Player;
import model.achievements.BeatTutorial;
import model.gameobject.items.Gloves;
import model.gameobject.items.Sword;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

class TestJsonWriter extends TestJson {
    // Referenced: JsonSerializationDemo project

    @Test
    void testWriterInvalidFile() {
        try {
            Game game = new Game(new Player(0, 100));
            JsonWriter writer = new JsonWriter("./data/my\0illegal:fileName.json");
            writer.open();
            fail("IOException was expected");
        } catch (IOException e) {
            // pass
        }
    }

    @Test
    void testWriterGeneralGame() {
        try {
            Player player = new Player(10, 10);
            Game game = new Game(player);
            game.addItem(new Gloves(0, 0));
            game.addItem(new Sword(10, 10));
            game.addAchievement(new BeatTutorial());
            player.obtainItem(new Sword(10, 10));
            JsonWriter writer = new JsonWriter("./data/testWriterGeneralGame.json");
            writer.open();
            writer.write(game);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterGeneralGame.json");
            game = reader.read();
            player = game.getPlayer();
            checkGame(false, false, player, 1, true, game);
            checkPlayer(10, 10, 10, 2, 10, false, player);
            assertTrue(game.containsAchievement(new BeatTutorial()));
            assertTrue(game.containsItem(new Gloves(0, 0)));
            assertTrue(game.containsItem(new Sword(10, 10)));
            assertTrue(player.containsItem(new Sword(10, 10)));
            
        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }
}
