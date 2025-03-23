package ui;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Image;

import javax.swing.Box;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;

import model.Game;
import model.gameobject.GameObject;
import model.gameobject.Player;
import model.gameobject.items.Gloves;
import model.gameobject.items.Item;
import model.gameobject.items.Sword;

public class ItemPanel extends JPanel {

    private Game game;
    private Player player;
    

    public ItemPanel(Game game){
        this.game = game;
        this.player = game.getPlayer();
        setBackground(new Color(180, 180, 180));
        setPreferredSize(new Dimension(200, 100));
        add(Box.createHorizontalStrut(10));
    }

    @Override
	protected void paintComponent(Graphics g) { 
		super.paintComponent(g);
		update(g);
	}

    public void setGame(Game game) {
        this.game = game;
        player = game.getPlayer();
    }

    public void update(Graphics g){

        for (Item item: player.getItems()) {
            int n = 0;
            drawGameObject(item, 10 + n*100, 10, 70, 70, g);
            n++;
        }
    }

    private void drawGameObject(GameObject go, int x, int y, int width, int height, Graphics g) {
        Image goImage = go.getIcon().getImage();
        Image scaledInstance = goImage.getScaledInstance(width, height, Image.SCALE_SMOOTH);
        ImageIcon icon = new ImageIcon(scaledInstance, go.getIcon().getDescription());
        g.drawImage(icon.getImage(), x, y, this);
    }
}
