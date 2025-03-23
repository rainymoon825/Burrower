package ui.actionlisteners;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

// ActionListener for "quit without saving" button; quits application
public class NoSaveButtonClickListener implements ActionListener {

    // https://docs.oracle.com/javase/tutorial/uiswing/events/actionlistener.html
    
    public NoSaveButtonClickListener() {

    }

    // EFFECTS: quit application without saving
    @Override
    public void actionPerformed(ActionEvent e) {
        System.exit(0);
    }
}
