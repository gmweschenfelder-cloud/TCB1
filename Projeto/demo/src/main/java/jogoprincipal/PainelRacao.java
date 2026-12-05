package jogoprincipal;

import javax.swing.*;

import objetosimportantes.Jogador;

import java.awt.*;

public class PainelRacao extends JPanel {

    private JLabel textoRacao = new JLabel("Quantidade de ração: ");
    private JLabel qntRacao = new JLabel("0 Kg");
    private JLabel textoFome = new JLabel("Fome: ");
    private JLabel qntFome = new JLabel("0");
    private JButton alimentarGalinha = new JButton("Alimentar Galinhas");

    private Font fonteGrande = new Font("Arial", Font.BOLD, 28);
    private Font fontePBotao = new Font("Arial", Font.BOLD, 24);

    public PainelRacao() {

        configurarPainel();
        iniciarComponentes();

        Timer timerRacao = new Timer(500, e -> {
            atualizarInformacoes();
        });
        timerRacao.start();

    }

    private void configurarPainel() {

        setBackground(Color.white);
        setBorder(BorderFactory.createLineBorder(Color.black, 5, true));
        setLayout(new GridBagLayout());
        setPreferredSize(new Dimension(50, 150));

    }

    private void iniciarComponentes() {

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.insets = new Insets(2, 2, 2, 2);
        textoRacao.setFont(fonteGrande);
        textoRacao.setForeground(Color.BLACK);
        add(textoRacao, gbc);

        gbc.gridy = 1;
        qntRacao.setFont(fonteGrande);
        qntRacao.setForeground(Color.BLACK);
        add(qntRacao, gbc);

        gbc.gridy = 2;
        textoFome.setFont(fonteGrande);
        textoFome.setForeground(Color.BLACK);
        add(textoFome, gbc);

        gbc.gridy = 3;
        qntFome.setFont(fonteGrande);
        qntFome.setForeground(Color.BLACK);
        add(qntFome, gbc);

        gbc.gridy = 4;
        alimentarGalinha.setFont(fontePBotao);
        alimentarGalinha.setForeground(Color.BLACK);
        alimentarGalinha.setBorder(BorderFactory.createLineBorder(Color.BLACK, 3, true));
        alimentarGalinha.setBackground(Color.white);
        alimentarGalinha.addActionListener(e -> {
            if (Jogador.racao > 0) {
                if (Jogador.fomeGalinhas > 0) {
                    Jogador.racao -= 1; 
                    Jogador.fomeGalinhas = Math.max(0, Jogador.fomeGalinhas - 10); 
                    atualizarInformacoes();
                } else {
                    JOptionPane.showMessageDialog(this, "Suas galinhas já estão sem fome!");
                }
            } else {
                JOptionPane.showMessageDialog(this, "Você não tem ração! Compre na loja.");
            }
        });
        add(alimentarGalinha, gbc);

    }

    public void atualizarInformacoes() {

        qntFome.setText("" + Jogador.fomeGalinhas);

        qntRacao.setText("" + Jogador.racao + " Kg");

    }

}
