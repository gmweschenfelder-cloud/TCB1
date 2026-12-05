package jogoprincipal;

import java.awt.Color;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;


public class TelaGameOver extends JFrame {
        public TelaGameOver() {
        setTitle("Happy Chickens - Game Over");
        setSize(500, 350);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridBagLayout());
        getContentPane().setBackground(Color.WHITE);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.insets = new Insets(10, 10, 10, 10);

        JLabel titulo = new JLabel("GAME OVER!");
        titulo.setFont(new Font("Arial", Font.BOLD, 36));
        titulo.setForeground(Color.RED);
        add(titulo, gbc);

        gbc.gridy = 1;
        JLabel motivo = new JLabel("Suas galinhas morreram de fome (100%).");
        motivo.setFont(new Font("Arial", Font.PLAIN, 18));
        add(motivo, gbc);

        gbc.gridy = 2;
        JButton btnReiniciar = new JButton("Jogar Novamente");
        btnReiniciar.setFont(new Font("Arial", Font.BOLD, 20));
        btnReiniciar.setBackground(Color.WHITE);
        btnReiniciar.setBorder(BorderFactory.createLineBorder(Color.BLACK, 3, true));
        btnReiniciar.addActionListener(e -> {
            dispose(); // Fecha o Game Over
            new TelaJogo().setVisible(true); // Abre um jogo novo limpo!
        });
        add(btnReiniciar, gbc);
    }
    }


