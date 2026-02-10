package zoologico.src.com.zoologico.modelo;
public class Repteil extends Animal {

    private String tipo;

    
    public Repteil(String nome, int idade, double peso, String especie, int energia, int saude, String tipo) {
        super(nome, idade, peso, especie, energia, saude);
        this.tipo = tipo;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
       @Override
    public void emitirsom() {
        System.out.println("o repteil esta fazendo barulho");
        setEnergia(getEnergia() - 20);
        if (getEnergia() < 0) {
        setEnergia(0);
    }
        setSaude(getSaude() - 20);
        if (getSaude() < 0) {
        setSaude(0);
    }
}

    

}