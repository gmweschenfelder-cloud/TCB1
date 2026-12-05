package tutorial;

import javax.swing.*;
import java.awt.*;

public class PainelTutorial extends JPanel {
    
    private ImageIcon cartaOriginal = new ImageIcon(getClass().getResource("/resources/carta.png"));
    private Image cartaDoAsafe = cartaOriginal.getImage().getScaledInstance(960, 520, Image.SCALE_SMOOTH);
    private JLabel cartaDoAsafeLabel = new JLabel(new ImageIcon(cartaDoAsafe));

    private JButton botaoVoltar = new JButton("Voltar");

    private ImageIcon documentoOriginal = new ImageIcon(getClass().getResource("/resources/documentoDoTutorial.png"));
    private Image documentoRedimensionado = documentoOriginal.getImage().getScaledInstance(960, 520, Image.SCALE_SMOOTH);
    private JLabel tutorialEscrito = new JLabel(new ImageIcon(documentoRedimensionado));

    private Font fonteTitulo = new Font("Arial", Font.BOLD, 58);
    private Font fonteGrande = new Font("Arial", Font.BOLD, 36);

    public PainelTutorial() {

        configurarPainelTutorial();
        adicionarComponentesDoTutorial();

    }
    
    private void configurarPainelTutorial() {

        setLayout(new GridBagLayout());
        setBackground(new Color(255, 235, 153));
        setOpaque(true);

    }

    private void adicionarComponentesDoTutorial() {

        GridBagConstraints gbc = new GridBagConstraints();

        botaoVoltar.setFont(fonteGrande);
        botaoVoltar.setSize(80, 60);
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.gridx = 0;
        gbc.gridy = 0;
        botaoVoltar.setBorder(BorderFactory.createLineBorder(Color.BLACK, 3, true));
        botaoVoltar.setBackground(Color.white);
        botaoVoltar.addActionListener(new FecharTela());
        add(botaoVoltar, gbc);

        cartaDoAsafeLabel.setPreferredSize(new Dimension(400, 500));
        gbc.insets = new Insets(0, 0, 0, 0);
        gbc.gridx = 1;
        gbc.gridy = 1;
        add(cartaDoAsafeLabel, gbc);

        tutorialEscrito.setPreferredSize(new Dimension(400, 500));
        gbc.gridx = 2;
        add(tutorialEscrito, gbc);

    }

}
