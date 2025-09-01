package exercicio5;

public class Peixe extends Animal {
    private String ambiente;

    public Peixe(String nome, int idade, String ambiente, String som) {
        super(nome, idade, som);
        this.ambiente = ambiente;
    }

    @Override
    public String caracteristicas() {
        return "Peixe - " + super.caracteristicas() + ", Ambiente: " + ambiente;
    }

    @Override
    public void emitirSom() {   
        System.out.println(nome + " emite esse som: " + som);
    }
}