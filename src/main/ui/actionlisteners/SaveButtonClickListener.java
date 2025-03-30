package ui.actionlisteners;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import model.Game;
import ui.Controls;

// ActionListener for quit after saving button; quits application after saving
public class SaveButtonClickListener implements ActionListener {

    // https://docs.oracle.com/javase/tutorial/uiswing/events/actionlistener.html
    private Controls controls;
    private Game game;

    public SaveButtonClickListener(Controls controls, Game game) {
        this.controls = controls;
        this.game = game;
    }

    // MODIFIES: save.json
    // EFFECTS: save to save.json and quit application
    @Override
    public void actionPerformed(ActionEvent e) {
        controls.saveGame();
        game.printLog();
        System.exit(0);
    }
}
