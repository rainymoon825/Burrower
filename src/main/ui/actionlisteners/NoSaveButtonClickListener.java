package ui.actionlisteners;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import model.Game;

// ActionListener for "quit without saving" button; quits application
public class NoSaveButtonClickListener implements ActionListener {

    // https://docs.oracle.com/javase/tutorial/uiswing/events/actionlistener.html
    Game game;

    public NoSaveButtonClickListener(Game game) {
        this.game = game;
    }

    // EFFECTS: quit application without saving
    @Override
    public void actionPerformed(ActionEvent e) {
        game.printLog();
        System.exit(0);
    }
}
