package jogoprincipal;

import javax.swing.*;

import dao.JogoDAO;
import objetosimportantes.Galinha;
import objetosimportantes.Jogador;
import tutorial.FecharTela;

import java.awt.*;

public class PainelBotoes extends JPanel {

    private JButton bLoja = new JButton("Loja");
    private JButton bVenderOvos = new JButton("Vender Ovos");
    private JButton bSalvarJogo = new JButton("Salvar Jogo");
    private JButton bVoltarProMenu = new JButton("Voltar");
    private Font fonteGrande = new Font("Arial", Font.BOLD, 28);
    private ScrollPanelGalinhas areaDasGalinhas;

    public PainelBotoes() {

        configurarPanel();
        iniciarComponentes();

    }

    private void configurarPanel() {

        setPreferredSize(new Dimension(200, 300));
        setLayout(new GridBagLayout());
        setBackground(Color.white);
        setBorder(BorderFactory.createLineBorder(Color.BLACK, 3, true));

    }

    private void iniciarComponentes() {

        GridBagConstraints gbc = new GridBagConstraints();

        bLoja.setFont(fonteGrande);
        bLoja.setSize(80, 60);
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.gridx = 0;
        gbc.gridy = 0;
        bLoja.setBorder(BorderFactory.createLineBorder(Color.BLACK, 3, true));
        bLoja.setBackground(Color.white);
        bLoja.addActionListener(new AbrirLoja());
        add(bLoja, gbc);

        bVenderOvos.setFont(fonteGrande);
        bVenderOvos.setSize(80, 60);
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.gridx = 0;
        gbc.gridy = 1;
        bVenderOvos.setBorder(BorderFactory.createLineBorder(Color.BLACK, 3, true));
        bVenderOvos.setBackground(Color.white);
        bVenderOvos.addActionListener(e -> {
            if (Jogador.ovosTotais > 0) {
                int precoPorOvo = 2;
                int ganho = Jogador.ovosTotais * precoPorOvo;

                Jogador.dinheiro += ganho;
                Jogador.ovosTotais = 0;
            } else {
                JOptionPane.showMessageDialog(null, "Você não tem ovos para vender!");
            }
        });
        add(bVenderOvos, gbc);

        bSalvarJogo.setFont(fonteGrande);
        bSalvarJogo.setSize(80, 60);
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.gridx = 0;
        gbc.gridy = 2;
        bSalvarJogo.setBorder(BorderFactory.createLineBorder(Color.BLACK, 3, true));
        bSalvarJogo.setBackground(Color.white);
        bSalvarJogo.addActionListener(e -> {

            JogoDAO dao = new JogoDAO();

            if (dao.salvarJogo()) {

                JOptionPane.showMessageDialog(this, "Jogo salvo!");
            } else {

                JOptionPane.showMessageDialog(this, "Erro ao salvar jogo", "Erro", JOptionPane.ERROR_MESSAGE);

            }

        });
        add(bSalvarJogo, gbc);

        bVoltarProMenu.setFont(fonteGrande);
        bVoltarProMenu.setSize(80, 60);
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.gridx = 0;
        gbc.gridy = 3;
        bVoltarProMenu.setBorder(BorderFactory.createLineBorder(Color.BLACK, 3, true));
        bVoltarProMenu.setBackground(Color.white);
        bVoltarProMenu.addActionListener(new FecharTela());
        bVoltarProMenu.setFont(fonteGrande);
        bVoltarProMenu.setSize(80, 60);
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.gridx = 0;
        gbc.gridy = 3;
        bVoltarProMenu.setBorder(BorderFactory.createLineBorder(Color.BLACK, 3, true));
        bVoltarProMenu.setBackground(Color.white);
        bVoltarProMenu.addActionListener(e -> {
            Window janelaAtual = SwingUtilities.getWindowAncestor(this);
            if (janelaAtual != null) {
                janelaAtual.dispose();
            }
        });
        add(bVoltarProMenu, gbc);

    }

    public void Salvar() {
        bSalvarJogo.addActionListener(e -> {
            if (new JogoDAO().salvarJogo()) {
                JOptionPane.showMessageDialog(this, "Jogo salvo!");
            } else {
                JOptionPane.showMessageDialog(this, "Erro ao salvar! Olhe o console.");
            }
        });
    }

}
