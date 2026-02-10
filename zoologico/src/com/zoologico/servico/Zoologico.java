package zoologico.src.com.zoologico.servico;
import java.util.ArrayList;

import zoologico.src.com.zoologico.modelo.Aves;
import zoologico.src.com.zoologico.modelo.BicoAve;
import zoologico.src.com.zoologico.modelo.Manifero;
import zoologico.src.com.zoologico.modelo.Repteil;

public class Zoologico {

    private ArrayList<Manifero> maniferos;
    private ArrayList<Repteil> repteils;
    private ArrayList<Aves> aves;

        public Zoologico() {
        this.maniferos = new ArrayList<>();
        this.repteils = new ArrayList<>();
        this.aves = new ArrayList<>();
    }


    // metedos para criar animais conforme a espécie.

    public void adcionarMamifero( String nome, int idade, double peso, String especie,
        int energia, int saude,String corPelo){

        Manifero novManifero = new Manifero(nome, idade, peso, especie, energia,saude,corPelo);
        maniferos.add(novManifero);
        
    }

    public void adcionarReptiel(String nome, int idade, double peso, String especie,
    int energia, int saude, String tipo) {
    Repteil novoRepteil = new Repteil(nome, idade, peso, especie,energia,saude, tipo);
    repteils.add(novoRepteil);
    System.out.println("Réptil adicionado!");
}

public void adcionarAve(String nome, int idade, double peso, String especie,
    int energia, int saude ,String corDaPena, BicoAve tipBicoAve) {
    Aves novaAve = new Aves(nome, idade, peso, especie,
        energia, saude, corDaPena, tipBicoAve);
    aves.add(novaAve);
    System.out.println("Ave adicionada!");
}
    // metodos para excluir os animais conforme a espécie
    
    public void removerAnimal(String nome){
      
        for(Manifero manifero : maniferos){
            if(manifero.getNome().equalsIgnoreCase(nome)){
                maniferos.remove(manifero);
                System.out.println("O animal:"+ nome +" foi removido com sucesso");
                return;
            }
        }
        
        for (Repteil rept : repteils){
            if(rept.getNome().equalsIgnoreCase(nome)){
                repteils.remove(rept);
                return;
            }
        }

        for(Aves ave: aves){
            if(ave.getNome().equalsIgnoreCase(nome)){
                aves.remove(ave);
                return;
            }
        }
        System.out.println("O animal:"+ nome+ " não foi encontrado");

    }

    public void listarAnimais(){

        System.out.println("==== Animais no Zoológico====");

        System.out.println("\n ---Mamifero---");
        for(Manifero manifero: maniferos){
            System.out.println("Nome:"+ manifero.getNome()+" \n" + "Idade:"+ manifero.getIdade());
        }
        System.out.println("\n --- Repteis---");
        for(Repteil repteil: repteils){
            System.out.println("Nome:"+ repteil.getNome()+ "\n" + "Idade:"+ repteil.getIdade());

        }
        System.out.println("\n ---Aves---");
        for(Aves ave : aves){
            System.out.println("Nome:"+ ave.getNome()+"\n" + "Idade:"+ ave.getIdade());

        }


    }
    public void alimentarTodosAnimais(){
        for(Manifero manifero: maniferos){
          manifero.alimentar();
        }
        for(Repteil repteil: repteils){
            repteil.alimentar();
        }
        
        for(Aves ave : aves){
           ave.alimentar();

        }
        System.out.println("Todos os animais foram alimentados");

     }
     public void emitirSomTodos() {
    System.out.println("\n=== Todos os animais emitindo som ===");
    
    for (Manifero m : maniferos) {
        System.out.print(m.getNome() + ": ");
        m.emitirsom();
    }
    
    for (Repteil r : repteils) {
        System.out.print(r.getNome() + ": ");
        r.emitirsom();
    }
    
    for (Aves a : aves) {
        System.out.print(a.getNome() + ": ");
        a.emitirsom();
    }
}
     
    
}









