package exercicio8;

public class TesteSenha {
    public static void main(String[] args) {
        ValidadorSenha v = new ValidadorSenha();
        try {
            v.validarSenha("123");
        } catch (SenhaInvalidaException e) {
            System.out.println("Erro. " + e.getMessage());
        }
    }
}
