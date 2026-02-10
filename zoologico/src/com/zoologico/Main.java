package zoologico.src.com.zoologico;

import zoologico.src.com.zoologico.modelo.BicoAve;
import zoologico.src.com.zoologico.servico.Zoologico;

public class Main {
    public static void main(String[] args) {
        
        Zoologico zoologico = new Zoologico();

        zoologico.adcionarMamifero("CACHORRO", 2, 12.0, "VIRA LATA", 
        100, 100, "PRETO");
        zoologico.adcionarAve("AGUIA",4,4.500,"Harpia", 
        100,    100, "PRETO", BicoAve.LONGO);
        zoologico.adcionarReptiel("largato", 2,3.500, "iguana",
         100, 100 , "silvestre");


         zoologico.emitirSomTodos();
         zoologico.listarAnimais();
         zoologico.removerAnimal("CACHORRO");
         zoologico.alimentarTodosAnimais();
//            
    
    }
}