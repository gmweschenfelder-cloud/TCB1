package jogoprincipal;

import java.awt.*;
import java.net.URL;

import javax.swing.*;

import objetosimportantes.Galinha;

public class PainelGalinha extends JPanel {

    private Galinha galinha;
    private JLabel imagemGalinha;
    private JLabel nome;
    private JLabel ovoColocados;
    private JLabel raca;
    private Font fonteNome = new Font("Arial", Font.BOLD, 28);
    private Font fonteInfo = new Font("Arial", Font.BOLD, 14);

    public PainelGalinha(Galinha galinha) {
        this.galinha = galinha;

        configurarPanel();
        iniciarComponentes();
        atualizarInformacoes();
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

        JPanel painelDireita = new JPanel(new GridLayout(2, 1, 0, 6));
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

        } 
        else{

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

}
