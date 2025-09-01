package exercicio10;

class Administrador implements Autenticavel {
    private String nome;
    private String senha;

    public Administrador(String nome, String senha) {
        this.nome = nome;
        this.senha = senha;
    }

    @Override
    public boolean autenticar(String senhaDigitada) {
        return senha.equals(senhaDigitada);
    }

    @Override
    public String getNome() {
        return nome;
    }
}