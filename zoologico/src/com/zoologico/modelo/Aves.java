package zoologico.src.com.zoologico.modelo;

public class Aves extends Animal {

    private String corDaPena;
    private BicoAve tipBicoAve;
    
    public Aves(String nome, int idade, double peso, String especie, int energia, int saude, String corDaPena,
            BicoAve tipBicoAve) {
        super(nome, idade, peso, especie, energia, saude);
        this.corDaPena = corDaPena;
        this.tipBicoAve = tipBicoAve;
    }
    
    public String getCorDaPena() {
        return corDaPena;
    }
    public void setCorDaPena(String corDaPena) {
        this.corDaPena = corDaPena;
    }
    public BicoAve getTipBicoAve() {
        return tipBicoAve;
    }
    public void setTipBicoAve(BicoAve tipBicoAve) {
        this.tipBicoAve = tipBicoAve;
    }
    
    @Override
    public void emitirsom() {
        System.out.println("A ave esta fazendo barulho");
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
