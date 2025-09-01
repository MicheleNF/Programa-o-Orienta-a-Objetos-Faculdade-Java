package exercicio5;

public class Pintinho extends Animal {

    public Pintinho (String nome, String tipoAlimentacao) {
        super (nome, tipoAlimentacao);
    }

    @Override
    public void emitirSom () {
        System.out.println("O som que o " + getNome() + " faz é PIU-PIU-PIU");
    }
    
}
