package ui;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Toolkit;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

import javax.swing.*;
import model.Game;
import model.Map;
import model.gameobject.items.Gloves;
import model.gameobject.items.Sword;

// Top level management: Initializes game, initialize panels at appropriate positions and visibilities, add keylistener, start timer
public class Spelunker extends JFrame {
    
    private Game game;
    private Map map;
    private GamePanel gp;
    private ItemPanel ip;
    private AchievementsPanel ap;
    private PersistencePanel pp;
    private Controls controls;

    // https://docs.oracle.com/javase/8/docs/api/javax/swing/JPanel.html
    // https://github.students.cs.ubc.ca/CPSC210/B02-SpaceInvadersBase
    // https://docs.oracle.com/javase/8/docs/api/java/awt/Window.html#setVisible-boolean-
    // https://docs.oracle.com/javase/8/docs/api/java/awt/BorderLayout.html
    @SuppressWarnings("methodlength")
    public Spelunker(Game g, Map m) {
        super("Spelunker");
        
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setUndecorated(false);
        setVisible(true);
        game = g;
        game.addItem(new Gloves(10, 10));
        game.addItem(new Sword(200, 10));
        map = m;
        gp = new GamePanel(game, map);
        ip = new ItemPanel(game, this);
        ap = new AchievementsPanel(game);
        controls = new Controls(game, gp, ip, ap, pp);
        pp = new PersistencePanel(controls);
        controls.setPP(pp);
        controls.setGame(game);
        add(gp);
        add(ip, BorderLayout.NORTH);
        add(ap, BorderLayout.SOUTH);
        add(pp, BorderLayout.EAST);
        ap.setVisible(false);
        pp.setVisible(false);
        addKeyListener(new KeyHandler());
        pack();
        setSize(1600, 1200);
        centreOnScreen();
        setVisible(true);
        controls.addTimer();
    }

    // https://github.students.cs.ubc.ca/CPSC210/B02-SpaceInvadersBase
    /*
	 * A key handler to respond to key events
	 */
    private class KeyHandler extends KeyAdapter {
        @Override
		public void keyPressed(KeyEvent e) {
            controls.keyPressed(e.getKeyCode());
        }
    }

    // https://github.students.cs.ubc.ca/CPSC210/B02-SpaceInvadersBase
    // Centres frame on desktop
	// modifies: this
	// effects:  location of frame is set so frame is centred on desktop
    private void centreOnScreen() {
        Dimension scrn = Toolkit.getDefaultToolkit().getScreenSize();
        setLocation((scrn.width - getWidth()) / 2, (scrn.height - getHeight()) / 2);
    }
}
