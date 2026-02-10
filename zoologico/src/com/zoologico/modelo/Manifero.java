
package zoologico.src.com.zoologico.modelo;
public class Manifero extends Animal {

    private String corDoPelo;

   
    public Manifero(String nome, int idade, double peso, String especie, int energia, int saude, String corDoPelo) {
        super(nome, idade, peso, especie, energia, saude);
        this.corDoPelo = corDoPelo;
    }
    

    public String getCorDoPelo() {
        return corDoPelo;
    }

    public void setCorDoPelo(String corDoPelo) {
        this.corDoPelo = corDoPelo;
    }
    @Override
    public void emitirsom() {
        System.out.println("O mamífero está fazendo barulho");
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
