public class ConversaoString {
    public static void main(String[] args) {
        try {
            String valor = "abc";
            int numero = Integer.parseInt(valor);
            System.out.println("Número convertido: " + numero);
        } catch (NumberFormatException e) {
            System.out.println("Valor inválido! Digite apenas números.");
        }
    }
}
