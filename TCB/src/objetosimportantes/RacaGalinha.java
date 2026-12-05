package objetosimportantes;

import java.util.Random;

public enum RacaGalinha {
    
    LEGHORN("Leghorn", "/resources/Leghorn.png"),
    ORPINGTON("Orpington", "/resources/Orpington.png"),
    RHODEISLAND("Rhode Island", "/resources/RhodeIsland.png"),
    AUSTRALORP("Australorp", "/resources/Australorp.png");


    private final String nome;
    private final String caminhoDaImagem;
    private static final Random RANDOM = new Random();

    RacaGalinha(String nome, String caminhoDaImagem) {

        this.nome = nome;
        this.caminhoDaImagem = caminhoDaImagem;
    }

    public static RacaGalinha sortear() {
        RacaGalinha[] todas = values();
        return todas[RANDOM.nextInt(todas.length)];
    }

    public static String buscarCaminhoPorNome(String nomeRaca) {

        for (RacaGalinha r : values()) {

            if (r.nome.equalsIgnoreCase(nomeRaca)) {

             return r.caminhoDaImagem;

            }
        }

        return LEGHORN.caminhoDaImagem;

    }   

    public String getNome() {

        return nome;
        
    }

    public String getCaminhoDaImagem() {

        return caminhoDaImagem;

    }

}
