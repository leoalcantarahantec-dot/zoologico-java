package zoologico.src.com.zoologico.modelo;
abstract class Animal  {

    private String nome;
    private int idade;
    private double peso;
    private String especie;

    private int energia;
    private int saude;

    public Animal(String nome, int idade, double peso, String especie, int energia, int saude) {
        this.nome = nome;
        this.idade = idade;
        this.peso = peso;
        this.especie = especie;
        this.energia = energia;
        this.saude = saude;
    }
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public int getIdade() {
        return idade;
    }
    public void setIdade(int idade) {
        this.idade = idade;
    }
    public double getPeso() {
        return peso;
    }
    public void setPeso(double peso) {
        this.peso = peso;
    }
    public String getEspecie() {
        return especie;
    }
    public void setEspecie(String especie) {
        this.especie = especie;
    }

    public int getEnergia() {
        return energia;
    }
    public void setEnergia(int energia) {
        this.energia = energia;
    }
    public int getSaude() {
        return saude;
    }
    public void setSaude(int saude) {
        this.saude = saude;
    }
    // metodos 
    
    public abstract void emitirsom();
       
    
    public void alimentar(){
        this.energia+= 20;
        if(this.energia> 100){
        this.energia = 100;
           }
        this.saude += 20;
        if(this.saude> 100){
            this.saude = 100;
        }
    }




    
}




