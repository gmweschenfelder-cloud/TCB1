package tutorial;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.SwingUtilities;

public class FecharTela implements ActionListener{
    
    public void actionPerformed(ActionEvent e) {

        Component origem = (Component) e.getSource();
        
        Window janela = SwingUtilities.getWindowAncestor(origem);

        if (janela != null) {
            janela.dispose();
        }

        
    }

}
