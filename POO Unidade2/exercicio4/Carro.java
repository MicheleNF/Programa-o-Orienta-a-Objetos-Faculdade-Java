package exercicio4;

public class Carro extends Veiculo {
    private String nome;
    private int portas;
    private String cor;

    public Carro(String modelo, int ano, String nome, int portas, String cor) {
        super(modelo, ano);
        this.nome = nome;
        this.portas = portas;
        this.cor = cor;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getPortas() {
        return portas;
    }

    public void setPortas(int portas) {
        this.portas = portas;
    }

    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    @Override
    public void imprimirInformacoes() {
        System.out.print("Tipo: Carro, ");
        super.imprimirInformacoes();
        System.out.println("Nome: " + nome + ", Portas: " + portas + ", Cor: " + cor);
    }
}