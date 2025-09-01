package exercicio5;

public class Pato extends Animal {
    public Pato (String nome, String tipoAlimentacao) {
        super (nome, tipoAlimentacao);
    }

    @Override
    public void emitirSom () {
        System.out.println("O som que o " + getNome() + " faz é QUÁ-QUÁ QUÁ-QUÁ");
    }

}
