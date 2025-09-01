package exercicio2;

public class Mamifero extends Animal {
    private String alimento; // Carnívoro, Herbívoro, Onívoro

    public Mamifero(String nome, int idade, String alimento) {
        super(nome, idade);
        this.alimento = alimento;
    }

    @Override
    public String caracteristicas() {
        return "Mamífero - " + super.caracteristicas() + ", Alimentação: " + alimento;
    }
}
