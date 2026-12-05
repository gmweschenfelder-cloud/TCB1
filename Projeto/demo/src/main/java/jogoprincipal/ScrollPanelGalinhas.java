package jogoprincipal;

import javax.swing.*;

import objetosimportantes.Galinha;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class ScrollPanelGalinhas extends JScrollPane {
 
    private JPanel painelLista;
    private List<PainelGalinha> galinhas = new ArrayList<>();

    public ScrollPanelGalinhas() {

        configurarPanel();
        iniciarComponentes();

    }

    private void configurarPanel() {

        setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        getVerticalScrollBar().setUnitIncrement(16);
        setBorder(BorderFactory.createLineBorder(Color.black));

    }

    private void iniciarComponentes() {

        painelLista = new JPanel();
        painelLista.setBackground(Color.white);
        painelLista.setLayout(new BoxLayout(painelLista, BoxLayout.Y_AXIS));
        painelLista.setBorder(BorderFactory.createEmptyBorder(5, 5,  5, 5));

        setViewportView(painelLista);
    }

    public void adicionarGalinha(Galinha novaGalinha) {

        if(!galinhas.isEmpty()) {

            painelLista.add(Box.createVerticalStrut(12));

        }

        PainelGalinha novoPanelGalinha = new PainelGalinha(novaGalinha);
        galinhas.add(novoPanelGalinha);
        painelLista.add(novoPanelGalinha);

        painelLista.revalidate();
        painelLista.repaint();
    }

    public List<PainelGalinha> getGalinhas() {

        return galinhas;

    }

    public void limparGalinhas() {
        galinhas.clear();
        painelLista.removeAll();
        painelLista.revalidate();
        painelLista.repaint();
    }



}
