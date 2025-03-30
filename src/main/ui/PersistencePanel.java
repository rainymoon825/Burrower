package ui;

import javax.swing.*;

import model.Game;
import ui.actionlisteners.LoadButtonClickListener;
import ui.actionlisteners.NoSaveButtonClickListener;
import ui.actionlisteners.SaveButtonClickListener;

import java.awt.*;

// JPanel for quitwithsaving/quitwithoutsaving/loading buttons
public class PersistencePanel extends JPanel {

    // https://docs.oracle.com/javase/8/docs/api/javax/swing/JPanel.html
    // https://docs.oracle.com/javase/7/docs/api/java/awt/Button.html
    // https://docs.oracle.com/javase/tutorial/uiswing/events/intro.html

    private JButton saveButton;
    private JButton noSaveButton;
    private JButton loadButton;
    private Game game;
    
    public PersistencePanel(Controls c, Game game) {
        setLayout(new FlowLayout(FlowLayout.LEFT));
        setBackground(new Color(180, 180, 180));
        setPreferredSize(new Dimension(200, 50));

        saveButton = new JButton("Save");
        noSaveButton = new JButton("Don't Save:" + "\n" + " You'll lose your progress");
        loadButton = new JButton("Load");

        saveButton.addActionListener(new SaveButtonClickListener(c, game));
        noSaveButton.addActionListener(new NoSaveButtonClickListener(game));
        loadButton.addActionListener(new LoadButtonClickListener(c));

        add(saveButton);
        add(noSaveButton);
        add(loadButton);
    }
}
