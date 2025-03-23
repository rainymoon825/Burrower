package ui.actionlisteners;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import ui.Controls;

// ActionListener for quit after saving button; quits application after saving
public class SaveButtonClickListener implements ActionListener {

    // https://docs.oracle.com/javase/tutorial/uiswing/events/actionlistener.html
    private Controls controls;

    public SaveButtonClickListener(Controls controls) {
        this.controls = controls;
    }

    // MODIFIES: save.json
    // EFFECTS: save to save.json and quit application
    @Override
    public void actionPerformed(ActionEvent e) {
        controls.saveGame();
        System.exit(0);
    }
}
