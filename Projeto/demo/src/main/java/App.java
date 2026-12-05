import dao.Conexao;
import menuinicial.TelaMenu;

public class App {
    public static void main(String[] args) throws Exception {
   
        Conexao.inicializarBanco();

        TelaMenu telaInicial = new TelaMenu();

        telaInicial.setVisible(true);

    }
}
