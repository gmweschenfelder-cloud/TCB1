package jogoprincipal;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AbrirLoja implements ActionListener {

    public void actionPerformed(ActionEvent e) {

        Loja frameLoja = new Loja();

        frameLoja.setVisible(true);

    }
    
}
