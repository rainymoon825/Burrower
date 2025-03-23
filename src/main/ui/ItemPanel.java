package ui;

import java.awt.*;
import java.util.HashMap;
import java.util.Map;

import javax.swing.*;

import model.Game;
import model.gameobject.Player;
import model.gameobject.items.Item;
import ui.actionlisteners.ItemButtonClickListener;

// JPanel for list of items player owns, left aligned
public class ItemPanel extends JPanel {

    // https://docs.oracle.com/javase/8/docs/api/javax/swing/JPanel.html
    // https://docs.oracle.com/javase/8/docs/api/javax/swing/JFrame.html
    // https://github.students.cs.ubc.ca/CPSC210/B02-SpaceInvadersBase
    // https://stackoverflow.com/questions/7252983/resizing-image-java-getscaledinstance
    // https://docs.oracle.com/javase/tutorial/uiswing/events/intro.html
    // https://docs.oracle.com/javase/8/docs/api/java/awt/FlowLayout.html
    // https://stackoverflow.com/questions/1097366/java-swing-revalidate-vs-repaint
    // https://docs.oracle.com/javase/tutorial/uiswing/components/tooltip.html

    private static final int ITEM_WIDTH = 70;
    private static final int ITEM_HEIGHT = 70;

    private Game game;
    private Player player;
    private Map<Item, JButton> itemToButtonMap;
    private JFrame frame;

    // https://docs.oracle.com/javase/8/docs/api/java/awt/FlowLayout.html
    

    public ItemPanel(Game game, JFrame frame) {
        this.game = game;
        this.player = game.getPlayer();
        this.itemToButtonMap = new HashMap<>();
        this.frame = frame;

        setBackground(new Color(180, 180, 180));
        setPreferredSize(new Dimension(200, 100));
        setLayout(new FlowLayout(FlowLayout.LEFT));
    }

    public void setGame(Game game) {
        this.game = game;
        player = game.getPlayer();
    }

    // https://stackoverflow.com/questions/1097366/java-swing-revalidate-vs-repaint
    // adds item button to list of item buttons if not already there
    public void update() {

        // no button replacements
        for (Item item : player.getItems()) {
            if (!itemToButtonMap.containsKey(item)) {
                JButton button = button(item);
                itemToButtonMap.put(item, button);
                add(button);
            }
        }
        revalidate();
        repaint();
    }

    // https://stackoverflow.com/questions/7252983/resizing-image-java-getscaledinstance
    // EFFECTS: creates a button with tooltiptext of description of item, and the image of item's icon. 
    // also adds the itemButtonClickListener
    private JButton button(Item item) {
        JButton button = new JButton();

        button.setToolTipText(item.getDescription());

        Image image = item.getIcon().getImage();
        Image scaledInstance = image.getScaledInstance(ITEM_WIDTH, ITEM_HEIGHT, Image.SCALE_SMOOTH);
        button.setIcon(new ImageIcon(scaledInstance));

        button.addActionListener(new ItemButtonClickListener(item, player, button, frame));

        return button;
    }
}
