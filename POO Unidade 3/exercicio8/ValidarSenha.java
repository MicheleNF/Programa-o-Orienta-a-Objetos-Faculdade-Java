package exercicio8;

class ValidadorSenha {
    public void validarSenha(String senha) throws SenhaInvalidaException {
        if (senha.length() < 6) {
            throw new SenhaInvalidaException("Senha deve ter pelo menos 6 caracteres!");
        }
        System.out.println("Senha válida.");
    }
}
