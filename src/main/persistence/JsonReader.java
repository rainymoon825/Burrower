package persistence;

import model.Game;
import model.Player;
import model.achievements.Achievement;
import model.achievements.BeatTutorial;
import model.gameobject.PlayerObject;
import model.gameobject.items.Gloves;
import model.gameobject.items.Item;
import model.gameobject.items.Sword;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.stream.Stream;

import org.json.*;


// Represents a reader that reads player/game from JSON data stored in file
public class JsonReader {
    // Referenced: JsonSerializationDemo project

    private String source;

    // EFFECTS: constructs reader to read from source file
    public JsonReader(String source) {
        this.source = source;
    }

    // EFFECTS: reads game from file and returns it;
    // throws IOException if an error occurs reading data from file
    public Game read() throws IOException {
        String jsonData = readFile(source);
        JSONObject jsonObject = new JSONObject(jsonData);
        return parseGame(jsonObject);
    }

    // EFFECTS: reads source file as string and returns it
    private String readFile(String source) throws IOException {
        StringBuilder contentBuilder = new StringBuilder();

        try (Stream<String> stream = Files.lines(Paths.get(source), StandardCharsets.UTF_8)) {
            stream.forEach(s -> contentBuilder.append(s));
        }

        return contentBuilder.toString();
    }

    // EFFECTS: parses game from JSON object and returns it
    private Game parseGame(JSONObject jsonObject) {
        boolean isOver = jsonObject.getBoolean("isOver");
        boolean gameCompleted = jsonObject.getBoolean("gameCompleted");
        int level = jsonObject.getInt("level");
        boolean isBeatTutorial = jsonObject.getBoolean("isBeatTutorial");
        Player player = parsePlayer(jsonObject.getJSONObject("player"));
        int mapX = jsonObject.getInt("mapX");
        int mapY = jsonObject.getInt("mapY");

        Game jsonGame = new Game(player);   

        addAchievements(jsonGame, jsonObject);
        jsonGame.setIsOver(isOver);
        jsonGame.setGameCompleted(gameCompleted);
        jsonGame.setLevel(level);
        jsonGame.setIsBeatTutorial(isBeatTutorial);
        jsonGame.setMapX(mapX);
        jsonGame.setMapY(mapY);
        addItems(jsonGame, jsonObject);

        return jsonGame;
    }

    // EFFECTS: parses playerObject from JSON object and returns it
    private PlayerObject parsePlayerObject(JSONObject jsonObject) {
        int posX = jsonObject.getInt("posX");
        int posY = jsonObject.getInt("posY");

        PlayerObject jsonPlayerObject = new PlayerObject(posX, posY);

        return jsonPlayerObject;
    }

    // EFFECTS: parses player from JSON object and returns it
    private Player parsePlayer(JSONObject jsonObject) {
        int health = jsonObject.getInt("health");
        int numBomb = jsonObject.getInt("numBomb");
        int attack = jsonObject.getInt("attack");
        boolean isThrowStraight = jsonObject.getBoolean("isThrowStraight");

        JSONObject playerObjJson = jsonObject.getJSONObject("playerObject");
        PlayerObject playerObj = parsePlayerObject(playerObjJson);

        Player jsonPlayer = new Player(playerObj);
        jsonPlayer.setHealth(health);
        jsonPlayer.setNumBomb(numBomb);
        jsonPlayer.setAttack(attack);
        jsonPlayer.setIsThrowStraight(isThrowStraight);

        addItems(jsonPlayer, jsonObject);

        return jsonPlayer;
    }

    // MODIFIES: game
    // EFFECTS: parses achievements from JSON object and adds them to game
    private void addAchievements(Game game, JSONObject jsonObject) {
        JSONArray jsonArray = jsonObject.getJSONArray("achievements");
        for (Object json : jsonArray) {
            JSONObject nextAchievement = (JSONObject) json;
            addAchievement(game, nextAchievement);
        }
    }

    // MODIFIES: game
    // EFFECTS: parses achievement from JSON object and adds it to game
    private void addAchievement(Game game, JSONObject jsonObject) {
        String name = jsonObject.getString("name");
        Achievement achievement;
        if (name.equals("You beat the tutorial!")) {
            achievement = new BeatTutorial();
            game.addAchievement(achievement);
        }
    }

    // MODIFIES: game
    // EFFECTS: parses achievements from JSON object and adds them to game
    private void addItems(Game game, JSONObject jsonObject) {
        JSONArray jsonArray = jsonObject.getJSONArray("items");
        for (Object json : jsonArray) {
            JSONObject nextItem = (JSONObject) json;
            addItem(game, nextItem);
        }
    }

    // MODIFIES: player
    // EFFECTS: parses items from JSON object and adds them to player
    private void addItems(Player player, JSONObject jsonObject) {
        JSONArray jsonArray = jsonObject.getJSONArray("items");
        for (Object json : jsonArray) {
            JSONObject nextItem = (JSONObject) json;
            addItem(player, nextItem);
        }
    }
    
    // MODIFIES: game
    // EFFECTS: parses item from JSON object and adds it to game
    private void addItem(Game game, JSONObject jsonObject) {
        String name = jsonObject.getString("name");
        int posX = jsonObject.getInt("posX");
        int posY = jsonObject.getInt("posY");

        if (name.equals("Sword")) {
            Item item = new Sword(posX, posY);
            game.addItem(item);
        } else if (name.equals("Gloves")) {
            Item item = new Gloves(posX, posY);
            game.addItem(item);
        }
    }

    // MODIFIES: player
    // EFFECTS: parses item from JSON object and adds it to player
    private void addItem(Player player, JSONObject jsonObject) {
        String name = jsonObject.getString("name");
        int posX = jsonObject.getInt("posX");
        int posY = jsonObject.getInt("posY");

        if (name.equals("Sword")) {
            Item item = new Sword(posX, posY);
            player.addItem(item);
        } else if (name.equals("Gloves")) {
            Item item = new Gloves(posX, posY);
            player.addItem(item);
        }
    }
}
