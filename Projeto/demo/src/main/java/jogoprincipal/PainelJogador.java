package jogoprincipal;

import javax.swing.*;

import objetosimportantes.Jogador;

import java.awt.*;
import java.util.prefs.PreferenceChangeEvent;

public class PainelJogador extends JPanel {

    private JLabel textoDinheiro = new JLabel("Dinheiro: ");
    private JLabel qntDinheiro = new JLabel("100,00$");
    private JLabel textoOvos = new JLabel("Ovos: ");
    private JLabel qntOvos = new JLabel("0");

    private Font fonteGrande = new Font("Arial", Font.BOLD, 28);

    public PainelJogador() {

        configurarPainel();
        iniciarComponentes();
        atualizarInformacoes();

        Timer tempoAtualizado = new Timer(500, e ->{
            atualizarInformacoes();
        });
        tempoAtualizado.start();
    }

    private void configurarPainel() {

        setBackground(Color.white);
        setBorder(BorderFactory.createLineBorder(Color.black, 5, true));
        setLayout(new GridBagLayout());
        setPreferredSize(new Dimension(100, 300));

    }

    private void iniciarComponentes() {

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.insets = new Insets(2, 2, 2, 2);
        textoDinheiro.setFont(fonteGrande);
        textoDinheiro.setForeground(Color.BLACK);
        add(textoDinheiro, gbc);

        gbc.gridy = 1;
        qntDinheiro.setFont(fonteGrande);
        qntDinheiro.setForeground(Color.BLACK);
        add(qntDinheiro, gbc);

        gbc.gridy = 2;
        textoOvos.setFont(fonteGrande);
        textoOvos.setForeground(Color.BLACK);
        add(textoOvos, gbc);

        gbc.gridy = 3;
        qntOvos.setFont(fonteGrande);
        qntOvos.setForeground(Color.BLACK);
        add(qntOvos, gbc);

    }

    public void atualizarInformacoes() {

        qntOvos.setText("" + Jogador.ovosTotais);

        qntDinheiro.setText("" + Jogador.dinheiro + ",00$");

    }

   

}
