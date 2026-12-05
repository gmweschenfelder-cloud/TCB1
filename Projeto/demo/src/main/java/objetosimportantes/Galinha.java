package objetosimportantes;

public class Galinha {
 
    private String nome;
    private int qntOvosColocados;
    private String raca;

    public Galinha(String nome, int qntOvosColocados, String raca) {

        this.nome = nome;
        this.qntOvosColocados = qntOvosColocados;
        this.raca = raca;

    }

    public Galinha(String nome) {

        this.nome = nome;
        this.qntOvosColocados = 0;
        this.raca = RacaGalinha.sortear().getNome();
    }

    public String getCaminhoDaImagem() {

        return RacaGalinha.buscarCaminhoPorNome(raca);

    }

    public void colocarOvos() {

        this.qntOvosColocados++;
    }

    public int coletarOvos() {
        int coletados = this.qntOvosColocados;
        this.qntOvosColocados = 0;
        return coletados;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getQntOvosColocados() {
        return qntOvosColocados;
    }

    public void setQntOvosColocados(int qntOvosColocados) {
        this.qntOvosColocados = qntOvosColocados;
    }

    public String getRaca() {
        return raca;
    }

    public void setRaca(String raca) {
        this.raca = raca;
    }



}
