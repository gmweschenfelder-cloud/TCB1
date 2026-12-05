package jogoprincipal;

import java.awt.*;
import javax.swing.*;

import objetosimportantes.Galinha;
import objetosimportantes.Jogador;

public class Loja extends JFrame {
  static  int precoGalinha = 100;

    public Loja() {

        configurarFrame();
        IniciarComponentes();

    }
    
    private void configurarFrame() {

        setTitle("Happy Chickens - Loja");
        setSize(400, 670);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setBackground(new Color(255, 235, 153));

    }

    private void IniciarComponentes() {

        JPanel painelBotoesLoja = new JPanel();
        painelBotoesLoja.setLayout(new GridBagLayout());
        painelBotoesLoja.setBackground(Color.white);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridy = 0;
        gbc.gridx = 0;
        gbc.insets = new Insets(5, 5, 5, 5);

        JButton comprarGalinha = new JButton("Comprar Galinha ($" + precoGalinha + ")");        

        //gbc.gridy = 0;
        //gbc.gridx = 0;
        //gbc.insets = new Insets(5, 5, 5, 5);
        comprarGalinha.setBorder(BorderFactory.createLineBorder(Color.BLACK, 3, true));
        comprarGalinha.setBackground(Color.white);
        comprarGalinha.addActionListener(e -> {
            if(Jogador.dinheiro >= precoGalinha) {
                Jogador.dinheiro -= precoGalinha; 
                precoGalinha *= 2;
                comprarGalinha.setText("Comprar Galinha ($" + precoGalinha + ")");
                String nome = JOptionPane.showInputDialog("Digite o nome da galinha:");
                Jogador.painelDasGalinhas.adicionarGalinha(new Galinha(nome));

            }else {
                JOptionPane.showMessageDialog(this, "Dinheiro insuficiente!");
            }
        });

        painelBotoesLoja.add(comprarGalinha, gbc);
        add(painelBotoesLoja);

        JButton ComprarRacao = new JButton("Comprar Ração($10)");
        gbc.gridx = 0;
        gbc.gridy = 1;

        ComprarRacao.addActionListener( e ->{
            int precoRacao = 10;
            int qntRacao = 10;

            if (Jogador.dinheiro >= precoRacao) {
                Jogador.dinheiro -= precoRacao;
                Jogador.racao += qntRacao;
                JOptionPane.showMessageDialog(this, "Você comprou +" + qntRacao + " de ração!");
    } else {
        JOptionPane.showMessageDialog(this, "Dinheiro insuficiente para comprar ração!");
            }
        });

        painelBotoesLoja.add(ComprarRacao, gbc);


      


    }

}
