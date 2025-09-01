package exercicio7;

public class TesteConta {
    public static void main(String[] args) {
        Conta c = new Conta();
        try {
            c.sacar(150);
        } catch (SaldoInsuficienteException e) {
            System.out.println("Erro. " + e.getMessage());
        }
    }
}