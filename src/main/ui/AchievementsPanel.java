package ui;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;

import javax.swing.Box;
import javax.swing.JLabel;
import javax.swing.JPanel;

import model.Game;
import model.achievements.Achievement;

// JPanel for all player achievements, left aligned
public class AchievementsPanel extends JPanel {

    // References: https://docs.oracle.com/javase/8/docs/api/javax/swing/JPanel.html
    // https://github.students.cs.ubc.ca/CPSC210/B02-SpaceInvadersBase
    // https://stackoverflow.com/questions/1097366/java-swing-revalidate-vs-repaint
    private static final int LBL_WIDTH = 250;
    private static final int LBL_HEIGHT = 30;

    private Game game;

    // https://docs.oracle.com/javase/8/docs/api/java/awt/FlowLayout.html
    public AchievementsPanel(Game g) {
        game = g;
        setBackground(new Color(180, 180, 180));
        setPreferredSize(new Dimension(300, 100));
        setLayout(new FlowLayout(FlowLayout.LEFT));
        update();
    }

    // https://stackoverflow.com/questions/1097366/java-swing-revalidate-vs-repaint
    // MODIFIES: this
    // EFFECTS: remove all current labels then add all game achievements
    // to match the current list of achievements completed
    public void update() {
        removeAll();

        for (Achievement achievement : game.getAchievements()) {
            JLabel label = new JLabel(achievement.getName());
            label.setPreferredSize(new Dimension(LBL_WIDTH, LBL_HEIGHT));
            add(label);
            add(Box.createVerticalStrut(10));
        }

        revalidate();
        repaint();
    }
}
