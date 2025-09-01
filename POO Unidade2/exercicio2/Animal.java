package exercicio2;

public class Animal {
    protected String nome;
    protected int idadeMeses;

    public Animal(String nome, int idadeMeses) {
        this.nome = nome;
        this.idadeMeses = idadeMeses;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdadeMeses() {
        return idadeMeses;
    }

    public void setIdadeMeses(int idadeMeses) {
        this.idadeMeses = idadeMeses;
    }

    public String idadeFormatada() {
        if (idadeMeses < 12) {
            return idadeMeses + " meses";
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
}
