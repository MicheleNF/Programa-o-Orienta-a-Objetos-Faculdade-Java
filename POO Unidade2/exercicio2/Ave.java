package exercicio2;

public class Ave extends Animal {
    private boolean voa;

    public Ave(String nome, int idade, boolean voa) {
        super(nome, idade);
        this.voa = voa;
    }

    @Override
    public String caracteristicas() {
        return "Ave - " + super.caracteristicas() + ", Voa: " + (voa ? "Sim" : "Não");
    }
}
