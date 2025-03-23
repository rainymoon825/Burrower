package ui;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

import javax.swing.Timer;

import model.Game;
import model.achievements.Achievement;
import model.gameobject.Player;
import model.gameobject.items.Item;
import persistence.JsonReader;
import persistence.JsonWriter;

public class Controls {
    
    // Referenced: https://www.w3schools.com/java/java_user_input.asp
    // Referenced: JsonSerializationDemo project

    private static final int INTERVAL = 10;
    private static final String JSON_STORE = "./data/save.json";
    private JsonWriter jsonWriter;
    private JsonReader jsonReader;
    Scanner scan;
    Game game;
    Player player;
    boolean quit;
    GamePanel gp;
    ItemPanel ip;
    
    public Controls(Game game, GamePanel gp, ItemPanel ip) {
        this.game = game;
        this.gp = gp;
        this.ip = ip;
        player = game.getPlayer();
        this.jsonWriter = new JsonWriter(JSON_STORE);
        this.jsonReader = new JsonReader(JSON_STORE);
        quit = false;
    }

    public void setGame(Game game) {
        this.game = game;
        player = game.getPlayer();
    }

    // Responds to key press codes
	// modifies: this
	// effects:  
	public void keyPressed(int keyCode) {
		if (keyCode == KeyEvent.VK_L) {
			loadGame();
        }
		else if (keyCode == KeyEvent.VK_A)
			player.run(-5);
		else if (keyCode == KeyEvent.VK_D)
			player.run(5);
        else if (keyCode == KeyEvent.VK_W)
            player.jump(5);
        else if (keyCode == KeyEvent.VK_O)
            for (Achievement achievement: game.getAchievements()) {
                System.out.println(achievement.getName());
            }
            // maybe make this a button
        else if (keyCode == KeyEvent.VK_Z)
            player.throwBomb();
        else if (keyCode == KeyEvent.VK_X)
            System.out.println("excavated");
        else if (keyCode == KeyEvent.VK_C)
            System.out.println("attacked");
        else if (keyCode == KeyEvent.VK_V) {
            for (Item item: game.getItems()) {
                player.obtainItem(item);
                game.removeItem(item);
            }
        }
        else if (keyCode == KeyEvent.VK_Q) {
            quit = true;
            System.out.println("Save?");
        }

        if (quit) {
            if (keyCode == KeyEvent.VK_Y) {
                saveGame();
                System.exit(0);
            } else if (keyCode == KeyEvent.VK_N) {
                System.exit(0);
            }
        }
	}

    // Set up timer
	// modifies: none
	// effects:  initializes a timer that updates game each
	//           INTERVAL milliseconds
	public void addTimer() {
		Timer t = new Timer(INTERVAL, new ActionListener(){
			@Override
			public void actionPerformed(ActionEvent ae) {
				gp.repaint(); 
				ip.repaint();
			}
		});
		
		t.start();
	}

    // EFFECTS: saves the game to file
    private void saveGame() {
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
    // EFFECTS: loads game from file
    private void loadGame() {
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
