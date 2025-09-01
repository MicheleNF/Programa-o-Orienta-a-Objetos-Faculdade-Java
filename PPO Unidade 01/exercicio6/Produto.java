package exercicio6;

public class Produto {
    private String nome;
    private double preco;

    public Produto(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }

    public String getNome() {
        return nome;
    }
    
    public double getPreco() {
        return preco;
    }

    public double calcularPrecoComDesconto(double descontoPercentual) {
        if (descontoPercentual < 0 || descontoPercentual > 100) {
            System.out.println("Desconto invalido! Deve ser entre 0 a 100%");
            return preco; // Return original price if discount is invalid
        }
        return preco - (preco * descontoPercentual / 100); // Correct discount calculation
    }

    public void exibirDetalhes() {
        System.out.println("\nProduto: " + nome);
        System.out.println("Preço: R$ " + preco);
        System.out.println("Preço com desconto R$" + calcularPrecoComDesconto(preco));
    }
}
