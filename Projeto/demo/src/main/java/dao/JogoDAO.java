package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import jogoprincipal.PainelGalinha;
import objetosimportantes.Galinha;
import objetosimportantes.Jogador;

public class JogoDAO {

    public boolean salvarJogo() {
        String sqlJogador = "UPDATE jogador SET dinheiro = ?, ovos_totais = ?, fome_galinhas = ?, racao = ? WHERE id = 1";
        String sqlLimparGalinhas = "DELETE FROM galinhas";
        String sqlInserirGalinha = "INSERT INTO galinhas (nome, qnt_ovos, raca) VALUES (?, ?, ?)";

        try (Connection conexao = Conexao.conectar()) {

            try (PreparedStatement stmtJog = conexao.prepareStatement(sqlJogador)) {
                stmtJog.setInt(1, Jogador.dinheiro);
                stmtJog.setInt(2, Jogador.ovosTotais);
                stmtJog.setInt(3, Jogador.fomeGalinhas);
                stmtJog.setInt(4, Jogador.racao);
                stmtJog.executeUpdate();
            }

            try (PreparedStatement stmtLimpar = conexao.prepareStatement(sqlLimparGalinhas)) {

                stmtLimpar.executeUpdate();
            }

            try (PreparedStatement stmtGal = conexao.prepareStatement(sqlInserirGalinha)) {

                for (PainelGalinha card : Jogador.painelDasGalinhas.getGalinhas()) {

                    Galinha g = card.getGalinha();
                    stmtGal.setString(1, g.getNome());
                    stmtGal.setInt(2, g.getQntOvosColocados());
                    stmtGal.setString(3, g.getRaca());
                    stmtGal.executeUpdate();
                }
            }

            return true;

        } catch (SQLException ex) {

            System.out.println("Erro ao salvar jogo: " + ex.getMessage());
            return false;
        }
    }

    public void carregarJogo() {

        String sqlJogador = "SELECT * FROM jogador WHERE id = 1";
        String sqlGalinhas = "SELECT * FROM galinhas";

        try (Connection conexao = Conexao.conectar()) {

            try (PreparedStatement stmtJog = conexao.prepareStatement(sqlJogador);

                    ResultSet rs = stmtJog.executeQuery()) {

                if (rs.next()) {

                    Jogador.dinheiro = rs.getInt("dinheiro");
                    Jogador.ovosTotais = rs.getInt("ovos_totais");
                    Jogador.fomeGalinhas = rs.getInt("fome_galinhas");
                    Jogador.racao = rs.getInt("racao");

                }
            }

            try (PreparedStatement stmtGal = conexao.prepareStatement(sqlGalinhas);

                    ResultSet rs = stmtGal.executeQuery()) {

                Jogador.painelDasGalinhas.limparGalinhas();

                while (rs.next()) {

                    String nome = rs.getString("nome");
                    int ovos = rs.getInt("qnt_ovos");
                    String raca = rs.getString("raca");

                    Jogador.painelDasGalinhas.adicionarGalinha(new Galinha(nome, ovos, raca));
                }
            }

        } catch (SQLException ex) {

            System.out.println("Erro ao carregar jogo: " + ex.getMessage());

        }
    }

    public void resetarBanco() {
        String Limpar = "DELETE FROM galinhas";
        String ResetarJogador = "UPDATE jogador SET dinheiro = 100, ovos_totais = 0, fome_galinhas = 0, racao = 0 WHERE id = 1";

        try (Connection conexao = Conexao.conectar()) {

            try (PreparedStatement stmtGal = conexao.prepareStatement(Limpar)) {
                stmtGal.executeUpdate();
            }

            try (PreparedStatement stmtJog = conexao.prepareStatement(ResetarJogador)) {
                stmtJog.executeUpdate();
            }

        } catch (SQLException ex) {
            System.out.println("Erro ao resetar banco de dados: " + ex.getMessage());
        }
    }

}
