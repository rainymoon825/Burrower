package ui;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

import javax.swing.*;
import model.Game;
import model.Map;
import model.gameobject.Player;
import model.gameobject.items.Gloves;
import ui.GamePanel;
import ui.ItemPanel;

public class Spelunker extends JFrame {
    
    private Game game;
    private Player player;
    private Map map;
	private GamePanel gp;
	private ItemPanel ip;
    private Controls controls;

    public Spelunker(Game g, Map m){
        super("Spelunker");
        
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setUndecorated(false);
        setVisible(true);
        game = g;
        g.addItem(new Gloves(10, 10));
        player = g.getPlayer();
        map = m;
		gp = new GamePanel(game, map);
		ip = new ItemPanel(game);
        controls = new Controls(g, gp, ip);
        controls.setGame(g);
		add(gp);
		add(ip, BorderLayout.NORTH);
		addKeyListener(new KeyHandler());
		pack();
        setSize(1600, 1200);
		centreOnScreen();
		setVisible(true);
        controls.addTimer();
    }

    /*
	 * A key handler to respond to key events
	 */
	private class KeyHandler extends KeyAdapter {
		@Override
		public void keyPressed(KeyEvent e) {
			controls.keyPressed(e.getKeyCode());
		}
	}

    // Centres frame on desktop
	// modifies: this
	// effects:  location of frame is set so frame is centred on desktop
	private void centreOnScreen() {
		Dimension scrn = Toolkit.getDefaultToolkit().getScreenSize();
		setLocation((scrn.width - getWidth()) / 2, (scrn.height - getHeight()) / 2);
	}
}
