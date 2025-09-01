package exercicio4;

public class Moto extends Veiculo {
    private String nome;
    private String cor;

    public Moto(String modelo, int ano, String nome, String cor) {
        super(modelo, ano);
        this.nome = nome;
        this.cor = cor;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    @Override
    public void imprimirInformacoes() {
        System.out.print("Tipo: Moto, ");
        super.imprimirInformacoes();
        System.out.println("Nome: " + nome + ", Cor: " + cor);
    }
}