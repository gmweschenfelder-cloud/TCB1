package menuinicial;

import javax.swing.*;
import java.awt.*;

public class PainelMenu extends JPanel {

    private JLabel tituloDoJogo = new JLabel("Happy Chickens");
    private JButton botaoJogar = new JButton("Jogar");
    private JButton botaoTutorial = new JButton("Tutorial");
    private Font fonteTitulo = new Font("Arial", Font.BOLD, 58);
    private Font fonteGrande = new Font("Arial", Font.BOLD, 52);

    public PainelMenu() {

        configurarPainelMenu();
        iniciarComponentes();
    }

    private void configurarPainelMenu() {

        setLayout(new GridBagLayout());
        setBackground(new Color(255, 235, 153));
        setOpaque(true);

    }

    private void iniciarComponentes() {

        GridBagConstraints gbc = new GridBagConstraints();

        gbc.insets = new Insets(15, 15, 15, 15);
        tituloDoJogo.setFont(fonteTitulo);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 1;
        gbc.weighty = 0;
        gbc.anchor = GridBagConstraints.NORTH;
        add(tituloDoJogo, gbc);

        gbc.insets = new Insets(10, 0, 10, 0);
        botaoJogar.setFont(fonteGrande);
        botaoJogar.setFocusPainted(false);
        botaoJogar.setPreferredSize(new Dimension(256, 67));
        gbc.weightx = 1;
        gbc.weighty = 0;
        botaoJogar.setBackground(Color.WHITE);
        botaoJogar.setBorder(BorderFactory.createLineBorder(Color.BLACK, 3, true));
        gbc.gridy = 1;
        add(botaoJogar, gbc);
        botaoJogar.addActionListener(new AbrirJogoPrincipal());

        botaoTutorial.setFont(fonteGrande);
        botaoTutorial.setFocusPainted(false);
        botaoTutorial.setPreferredSize(new Dimension(256, 67));
        botaoTutorial.setBackground(Color.WHITE);
        botaoTutorial.setBorder(BorderFactory.createLineBorder(Color.BLACK, 3, true));
        gbc.gridy = 2;
        add(botaoTutorial, gbc);
        botaoTutorial.addActionListener(new AbrirTelaTutorial());

    }

    
}
