package objetosimportantes;

import jogoprincipal.ScrollPanelGalinhas;

public class Jogador {

    public static boolean gameOver = false;

    public static int dinheiro = 100;
    public static int ovosTotais = 0;
    public static int fomeGalinhas = 0;
    public static int racao = 0;

    public static void resetarJogo() {
        dinheiro = 100;
        ovosTotais = 0;
        racao = 0;
        fomeGalinhas = 0;
        gameOver = false;
    }

    public static ScrollPanelGalinhas painelDasGalinhas;

}
