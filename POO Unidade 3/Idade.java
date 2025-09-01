public class Idade {
    public static void verificarIdade(int idade) {
        if (idade < 0 || idade > 150) {
            throw new IllegalArgumentException("Idade inválida! Deve estar entre 0 e 150.");
        }
        System.out.println("Idade válida: " + idade);
    }

    public static void main(String[] args) {
        verificarIdade(25); 
        verificarIdade(200);
}
}
