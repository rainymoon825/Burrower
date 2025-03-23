package ui.actionlisteners;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;

import model.gameobject.Player;
import model.gameobject.items.Item;


// Actionlistener for ItemPanel; Enable/disable items for player and toggle borders based on click. 
public class ItemButtonClickListener implements ActionListener {

    // https://docs.oracle.com/javase/tutorial/uiswing/events/actionlistener.html
    // https://docs.oracle.com/javase/8/docs/api/javax/swing/BorderFactory.html
    // https://stackoverflow.com/questions/8074316/keylistener-not-working-after-clicking-button
    private Item item;
    private Player player;
    private JButton button;
    private JFrame frame;
    
    public ItemButtonClickListener(Item item, Player player, JButton button, JFrame frame) {
        this.item = item;
        this.player = player;
        this.button = button;
        this.frame = frame;
    }

    // Modifies: Player, ItemPanel
    // Effects: If currently enabled, disable and add red border. If currently disabled, enable and remove border.
    // request to shift focus back to keylistener (attached to frame)
    @Override
    public void actionPerformed(ActionEvent e) {
        // toggle
        if (player.isEnabled(item)) {
            player.disable(item);
            button.setBorder(BorderFactory.createLineBorder(Color.RED, 3));
        } else {
            player.enable(item);
            button.setBorder(BorderFactory.createEmptyBorder());
        }

        frame.requestFocus();
    }
}
