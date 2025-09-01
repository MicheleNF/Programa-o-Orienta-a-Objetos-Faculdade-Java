package exercicio5;


public class ZooApp {
    public static void main(String [] args){
        Animal pintinho = new Pintinho ("Pintinho", "Quirera ou ração" );
        Animal pato = new Pato ("Pato", "Ração, vegetais, sementes.");
        
        pintinho.exibirDetalhes();
        pintinho.emitirSom();
        

        System.out.println();
        pato.exibirDetalhes();
        pato.emitirSom();
    }

    
}
