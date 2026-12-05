package jogoprincipal;

import java.awt.*;
import javax.swing.JFrame;

import dao.JogoDAO;



public class TelaJogo extends JFrame{

    public TelaJogo() {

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

       PainelPrincipalJogo painel = new PainelPrincipalJogo();

       add(painel);

    }

    

    

    
    
}
