package jogoprincipal;

import java.awt.*;
import java.net.URL;

import javax.swing.*;

import dao.JogoDAO;
import objetosimportantes.Galinha;
import objetosimportantes.Jogador;

public class PainelGalinha extends JPanel {

    private Galinha galinha;
    private JLabel imagemGalinha;
    private JLabel nome;
    private JLabel ovoColocados;
    private JLabel raca;
    private Font fonteNome = new Font("Arial", Font.BOLD, 28);
    private Font fonteInfo = new Font("Arial", Font.BOLD, 14);
    private Timer tempo = new Timer(5000, null);

    JPanel painelDireita = new JPanel(new GridLayout(3, 1, 0, 4));
    JButton coletarOvos = new JButton("Coletar");

    public void coletarOvos() {
        coletarOvos.addActionListener(e -> {
            int ovosColetados = galinha.coletarOvos();

            if (ovosColetados > 0) {
                Jogador.ovosTotais += ovosColetados;
                atualizarInformacoes();
            }
        });
        coletarOvos.setBorder(BorderFactory.createLineBorder(Color.BLACK, 3, true));
        coletarOvos.setBackground(Color.white);
        coletarOvos.setFont(fonteInfo);
        painelDireita.add(ovoColocados);
        painelDireita.add(raca);
        painelDireita.add(coletarOvos);
        add(painelDireita, BorderLayout.EAST);

    }

    public PainelGalinha(Galinha galinha) {
        this.galinha = galinha;

        configurarPanel();
        iniciarComponentes();
        coletarOvos();
        atualizarInformacoes();

        IniciarProducaoOvos();

    }

    public void IniciarProducaoOvos() {
        tempo.addActionListener(e -> {
            if (Jogador.gameOver) {
                tempo.stop();
                return;
            }

            Jogador.fomeGalinhas = Math.min(100, Jogador.fomeGalinhas + 2);

            if (Jogador.fomeGalinhas >= 100) {
                Jogador.gameOver = true;
                tempo.stop();

                Jogador.resetarJogo();
                new JogoDAO().resetarBanco();

                Window janelaAtual = SwingUtilities.getWindowAncestor(this);
                if (janelaAtual != null) {
                    janelaAtual.dispose();
                }

                new TelaGameOver().setVisible(true);
                return;
            }

            galinha.colocarOvos();
            atualizarInformacoes();
        });
        tempo.start();
    }

    public void configurarPanel() {

        setBackground(Color.white);
        setPreferredSize(new Dimension(500, 100));
        setLayout(new BorderLayout(20, 0));
        setBorder(BorderFactory.createLineBorder(Color.BLACK, 4, true));

    }

    private void iniciarComponentes() {

        imagemGalinha = new JLabel();
        imagemGalinha.setPreferredSize(new Dimension(80, 80));
        imagemGalinha.setHorizontalAlignment(SwingConstants.CENTER);
        carregarImagemRaca();
        add(imagemGalinha, BorderLayout.WEST);

        nome = new JLabel();
        nome.setFont(fonteNome);
        nome.setForeground(Color.black);
        add(nome, BorderLayout.CENTER);

        painelDireita.setOpaque(false);
        painelDireita.setBorder(BorderFactory.createEmptyBorder(12, 0, 12, 0));

        ovoColocados = new JLabel();
        ovoColocados.setFont(fonteInfo);
        ovoColocados.setForeground(Color.black);

        raca = new JLabel();
        raca.setFont(fonteInfo);
        raca.setForeground(Color.black);

        painelDireita.add(ovoColocados);
        painelDireita.add(raca);
        add(painelDireita, BorderLayout.EAST);

    }

    private void carregarImagemRaca() {

        String caminho = galinha.getCaminhoDaImagem();

        URL urlImagem = getClass().getResource(caminho);

        if (urlImagem != null) {

            ImageIcon iconOriginal = new ImageIcon(urlImagem);

            Image imgAjustada = iconOriginal.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH);

            imagemGalinha.setIcon(new ImageIcon(imgAjustada));

        } else {

            imagemGalinha.setText("[Img]");

        }
    }

    public void atualizarInformacoes() {

        nome.setText(galinha.getNome());

        ovoColocados.setText("Ovos Colocados: " + galinha.getQntOvosColocados());

        raca.setText("Tipo: " + galinha.getRaca());

    }

    public Galinha getGalinha() {

        return galinha;

    }

    public void pararTimers() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'pararTimers'");
    }

}
