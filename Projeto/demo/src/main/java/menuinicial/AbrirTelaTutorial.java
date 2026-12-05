package menuinicial;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import tutorial.TelaTutorial;

public class AbrirTelaTutorial implements ActionListener {
    
    public void actionPerformed(ActionEvent e) {

        TelaTutorial telaTutorial = new TelaTutorial();

        telaTutorial.setVisible(true);

    }

}
