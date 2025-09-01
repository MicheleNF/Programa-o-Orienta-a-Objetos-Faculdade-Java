package exercicio5;

public class Ave extends Animal {
    private boolean voa;

    public Ave(String nome, int idade, boolean voa, String som) {
        super(nome, idade, som);
        this.voa = voa;
    }

    @Override
    public String caracteristicas() {
        return "Ave - " + super.caracteristicas() + ", Voa: " + (voa ? "Sim" : "Não");
    }

    @Override
    public void emitirSom() {
        System.out.println(nome + " emite esse som: " + som);
    }
}