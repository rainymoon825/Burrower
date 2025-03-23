package ui.actionlisteners;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import ui.Controls;

// ActionListener for load button; loads saved game upon click
public class LoadButtonClickListener implements ActionListener {
    
    // https://docs.oracle.com/javase/tutorial/uiswing/events/actionlistener.html
    private Controls controls;

    public LoadButtonClickListener(Controls controls) {
        this.controls = controls;
    }

    // MODIFIES: Game
    // EFFECTS: load game state
    @Override
    public void actionPerformed(ActionEvent e) {
        controls.loadGame();
    }
}
