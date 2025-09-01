package exercicio2;

public class Peixe extends Animal {
    private String ambiente; // Água Doce, Água Salgada

    public Peixe(String nome, int idade, String ambiente) {
        super(nome, idade);
        this.ambiente = ambiente;
    }

    @Override
    public String caracteristicas() {
        return "Peixe - " + super.caracteristicas() + ", Ambiente: " + ambiente;
    }
}
