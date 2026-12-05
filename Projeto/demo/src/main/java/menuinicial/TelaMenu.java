package menuinicial;

import java.awt.Color;

import javax.swing.JFrame;

public class TelaMenu extends JFrame {

    public TelaMenu() {

        configurarFrame();
        adicionarPainel();

    }
    
    private void configurarFrame() {

        setTitle("Happy Chickens");
        setSize(1280, 720);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setBackground(new Color(255, 235, 153));

    }

    private void adicionarPainel() {

        PainelMenu painel = new PainelMenu();

        add(painel);

    }

}
