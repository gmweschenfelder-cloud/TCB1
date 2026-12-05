package tutorial;

import javax.swing.*;
import java.awt.*;

public class TelaTutorial extends JFrame {


    public TelaTutorial() {

        configurarTelaTutorial();
        adicionarPainelTutorial();
        setVisible(true);

    }

    private void configurarTelaTutorial() {

        setTitle("Happy Chickens - Tutorial");
        setSize(1280, 720);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setBackground(new Color(255, 235, 153));
        
    }

    private void adicionarPainelTutorial() {

        PainelTutorial painel = new PainelTutorial();
        
        add(painel);
        
    }

    

}
