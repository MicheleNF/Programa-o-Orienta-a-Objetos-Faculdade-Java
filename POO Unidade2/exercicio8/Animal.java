package exercicio8;

public class Animal {
    protected String nome;
    protected int idadeMeses;
    protected String som;

    public Animal(String nome, int idadeMeses, String som) {
        this.nome = nome;
        this.idadeMeses = idadeMeses;
        this.som = som;
    }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public int getIdadeMeses() { return idadeMeses; }
    public void setIdadeMeses(int idadeMeses) { this.idadeMeses = idadeMeses; }

    public String getSom() { return som; }
    public void setSom(String som) { this.som = som; }

    public String idadeFormatada() {
        if (idadeMeses < 12) {
            return idadeMeses + " mes(es)";
        } else {
            int anos = idadeMeses / 12;
            int meses = idadeMeses % 12;
            if (meses == 0) {
                return anos + " ano(s)";
            } else {
                return anos + " ano(s) e " + meses + " mes(es)";
            }
        }
    }

    public String caracteristicas() {
        return "Nome: " + nome + ", Idade: " + idadeFormatada();
    }

    public void emitirSom() {
        System.out.println(nome + " emite esse som: " + som);
    }
}
