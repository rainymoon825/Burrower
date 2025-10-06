package ui;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.swing.Timer;

import model.Game;
import model.Player;
import model.gameobject.PlayerObject;
import model.gameobject.items.Item;
import persistence.JsonReader;
import persistence.JsonWriter;

public class Controls {

    // References: https://www.w3schools.com/java/java_user_input.asp
    // Referenced: JsonSerializationDemo project

    private static final int INTERVAL = 10;
    private static final String JSON_STORE = "./data/save.json";
    private JsonWriter jsonWriter;
    private JsonReader jsonReader;
    private boolean clickedO;
    private boolean clickedQ;
    private Game game;
    private Player player;
    private PlayerObject playerObj;
    private GamePanel gp;
    private ItemPanel ip;
    private AchievementsPanel ap;
    private PersistencePanel pp;

    // Everything regarding controls (pressing keys). save/loadgame/timer included
    public Controls(Game game, GamePanel gp, ItemPanel ip, AchievementsPanel ap, PersistencePanel pp) {
        this.game = game;
        this.gp = gp;
        this.ip = ip;
        this.ap = ap;
        this.pp = pp;
        playerObj = game.getPlayer().getPlayerObject();
        this.jsonWriter = new JsonWriter(JSON_STORE);
        this.jsonReader = new JsonReader(JSON_STORE);

        clickedO = false;
        clickedQ = false;
    }

    public void setGame(Game game) {
        this.game = game;
        player = game.getPlayer();
    }

    public void setPP(PersistencePanel pp) {
        this.pp = pp;
    }

    // https://docs.oracle.com/javase/7/docs/api/java/awt/event/KeyListener.html
    // https://docs.oracle.com/javase/8/javafx/api/javafx/scene/input/KeyCode.html
    // https://stackoverflow.com/questions/15384486/java-concurrent-modification-exception-error
    // Responds to key press codes
    // modifies: game, achievementsPanel, gamePanel, ItemPanel, persistencePanel
    // effects: respond to various keyEvents
    @SuppressWarnings("methodlength")
    public void keyPressed(int keyCode) {

        if (keyCode == KeyEvent.VK_L) {
            loadGame();
        } else if (keyCode == KeyEvent.VK_LEFT) {
            // run left
            playerObj.run(-5);
        } else if (keyCode == KeyEvent.VK_RIGHT) {
            // run right
            playerObj.run(5);
        } else if (keyCode == KeyEvent.VK_UP) {
            // jump
            playerObj.jump(5);
        } else if (keyCode == KeyEvent.VK_O) {
            if (clickedO == false) {
                clickedO = !clickedO;
                ap.setVisible(true);
            } else {
                clickedO = !clickedO;
                ap.setVisible(false);
            }
        } else if (keyCode == KeyEvent.VK_Z) {
            player.throwBomb();
        } else if (keyCode == KeyEvent.VK_X) {
            System.out.println("excavated");
        } else if (keyCode == KeyEvent.VK_C) {
            System.out.println("attacked");
        } else if (keyCode == KeyEvent.VK_V) {
            List<Item> deleteList = new ArrayList<>();

            for (Item item : game.getItems()) {
                if (player.obtainItem(item)) {
                    deleteList.add(item);
                }
            }

            for (Item item : deleteList) {
                game.removeItem(item);
            }
        } else if (keyCode == KeyEvent.VK_ESCAPE) {
            if (clickedQ == false) {
                clickedQ = !clickedQ;
                pp.setVisible(true);
            } else {
                clickedQ = !clickedQ;
                pp.setVisible(false);
            }
        }

        game.isJumpOnceAchievement();
        game.isBeatTutorial();

        gp.repaint();
        ip.update();
        ap.update();
    }

    // https://github.students.cs.ubc.ca/CPSC210/B02-SpaceInvadersBase
    // Set up timer
    // modifies: none
    // effects: initializes a timer that updates game each
    // INTERVAL milliseconds
    public void addTimer() {
        Timer t = new Timer(INTERVAL, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent ae) {
                playerObj.update();
                gp.repaint();
                ip.update();
                ap.update();
            }
        });

        t.start();
    }

    // EFFECTS: saves the game to json file
    public void saveGame() {
        try {
            jsonWriter.open();
            jsonWriter.write(game);
            jsonWriter.close();
            System.out.println("Saved to " + JSON_STORE);
        } catch (FileNotFoundException e) {
            System.out.println("Unable to write to file: " + JSON_STORE);
        }
    }

    // MODIFIES: this
    // EFFECTS: loads game from json file
    public void loadGame() {
        try {
            game = jsonReader.read();
            this.setGame(game);
            gp.setGame(game);
            ip.setGame(game);

            System.out.println("Loaded from " + JSON_STORE);
        } catch (IOException e) {
            System.out.println("Unable to read from file: " + JSON_STORE);
        }
    }
}
