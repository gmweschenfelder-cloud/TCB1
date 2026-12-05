package jogoprincipal;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import javax.swing.JPanel;

import dao.JogoDAO;
import objetosimportantes.Jogador;

public class PainelPrincipalJogo extends JPanel {

    
    public PainelPrincipalJogo() {

        configurarPainelJogo();
        iniciarComponentes();
    }

    private void configurarPainelJogo() {

        setLayout(new GridBagLayout());
        setBackground(new Color(255, 235, 153));
        setOpaque(true);

    }

    

    private void iniciarComponentes() {

        GridBagConstraints gbc = new GridBagConstraints(); 

        ScrollPanelGalinhas areaDasGalinhas = new ScrollPanelGalinhas();
        Jogador.painelDasGalinhas = areaDasGalinhas;
        gbc.insets = new Insets(20, 20, 20, 20);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 1;
        gbc.weighty = 1;
        gbc.fill = GridBagConstraints.BOTH;
        areaDasGalinhas.setPreferredSize(new Dimension(500, 500));
        add(areaDasGalinhas, gbc);

        JogoDAO dao = new JogoDAO();
        dao.carregarJogo();


        PainelBotoes painelBotoes = new PainelBotoes();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.gridx = 3;
        gbc.gridy = 0;
        gbc.weightx = 0.15;
        gbc.weighty = 1;
        add(painelBotoes, gbc);


        PainelJogador areaDinheiroOvos = new PainelJogador();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.gridx = 3;
        gbc.gridy = 1;
        add(areaDinheiroOvos, gbc);

        PainelRacao areaRacao = new PainelRacao();
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0;
        add(areaRacao, gbc);

    }

    

}
