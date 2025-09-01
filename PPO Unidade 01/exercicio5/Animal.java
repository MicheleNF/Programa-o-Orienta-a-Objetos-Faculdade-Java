package exercicio5;

public class Animal {
    private String nome;
    private String tipoAlimentacao;

    public Animal(String nome, String tipoAlimentacao) {
        this.nome = nome;
        this.tipoAlimentacao = tipoAlimentacao;
    }

    public String getNome() {
        return nome;
    }

    public String getTipoAlimentacao () {
        return tipoAlimentacao;
    }

    public void emitirSom() {
        System.out.println(nome + " som ");
    }

    public void exibirDetalhes() {
        System.out.println("Nome: " + nome);
        System.out.println("Tipo de alimentação: " + tipoAlimentacao);
    }
}
