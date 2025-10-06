package ui;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Image;

import javax.swing.*;

import model.Game;
import model.Map;
import model.Player;
import model.gameobject.GameObject;
import model.gameobject.PlayerObject;
import model.gameobject.items.Item;


// JPanel for the actual game; draws player, every item in game's list of items, and more to come
public class GamePanel extends JPanel {

    // REFERENCES: 
    // https://github.students.cs.ubc.ca/CPSC210/B02-SpaceInvadersBase
    // https://docs.oracle.com/javase/8/docs/api/javax/swing/JPanel.html
    // https://docs.oracle.com/javase/8/docs/api/javax/swing/JComponent.html
    

    private static final String OVER = "Game Over!";
    private static final String REPLAY = "R to replay";
    private Game game;
    private Map map;
    private Player player;

    public GamePanel(Game g, Map m) {
        setPreferredSize(new Dimension(m.getMapX(), m.getMapY()));
        setBackground(new Color(56, 17, 9));
        this.game = g;
        this.map = m;
        player = game.getPlayer();
    }

    // https://github.students.cs.ubc.ca/CPSC210/B02-SpaceInvadersBase
    // MODIFIES: g
    // EFFECTS: same as drawGame, but it is automatically called by swing and calls drawGame
    @Override
	protected void paintComponent(Graphics g) { 
        super.paintComponent(g);
		
        drawGame(g);
		
        if (game.isGameOver()) {
            gameOver(g);
        }
    }

    public void setGame(Game game) {
        this.game = game;
        player = game.getPlayer();
    }

    // https://github.students.cs.ubc.ca/CPSC210/B02-SpaceInvadersBase
    // MODIFIES: g
    // EFFECTS: collection of all draw functions; draw the player and all game's list of items for now
    private void drawGame(Graphics g) {

        drawPlayer(g);

        for (Item item : game.getItems()) {
            drawGameObject(item, 70, 70, g);
        }
        
        //TODO: draw more
    }

    // https://stackoverflow.com/questions/7252983/resizing-image-java-getscaledinstance
    // MODIFIES: g
    // EFFECTS: draws any game object, of specified width and height (helper method)
    private void drawGameObject(GameObject go, int width, int height, Graphics g) {
        Image goImage = go.getIcon().getImage();
        Image scaledInstance = goImage.getScaledInstance(width, height, Image.SCALE_SMOOTH);
        ImageIcon icon = new ImageIcon(scaledInstance, go.getIcon().getDescription());
        g.drawImage(icon.getImage(), go.getPosX(), go.getPosY(), this);
    }

    // Draw player
	// modifies: g
	// effects:  draws player onto g
    private void drawPlayer(Graphics g) {

        drawGameObject(player.getPlayerObject(), 100, 100, g);
    }

    // https://github.students.cs.ubc.ca/CPSC210/B02-SpaceInvadersBase
    // Draws the "game over" message and replay instructions
	// modifies: g
	// effects:  draws "game over" and replay instructions onto g
    private void gameOver(Graphics g) {
        Color saved = g.getColor();
        g.setColor(new Color(0, 0, 0));
        g.setFont(new Font("Arial", 20, 20));
        FontMetrics fm = g.getFontMetrics();
        centreString(OVER, g, fm, map.getMapX() / 2);
        centreString(REPLAY, g, fm, map.getMapY() / 2 + 50);
        g.setColor(saved);
    }
    
    // https://github.students.cs.ubc.ca/CPSC210/B02-SpaceInvadersBase
    // Centres a string on the screen
	// modifies: g
	// effects:  centres the string str horizontally onto g at vertical position yPos
    private void centreString(String str, Graphics g, FontMetrics fm, int posY) {
        int width = fm.stringWidth(str);
        g.drawString(str, (map.getMapX() - width) / 2, posY);
    }
}
