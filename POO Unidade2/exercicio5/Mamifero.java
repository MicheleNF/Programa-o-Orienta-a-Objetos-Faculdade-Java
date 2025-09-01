package exercicio5;

public class Mamifero extends Animal {
    private String alimento;

    public Mamifero(String nome, int idade, String alimento, String som) {
        super(nome, idade, som);
        this.alimento = alimento;
    }

    @Override
    public String caracteristicas() {
        return "Mamífero - " + super.caracteristicas() + ", Alimentação: " + alimento;
    }

    @Override
    public void emitirSom() {
        System.out.println(nome + " emite esse som: " + som);
    }
}