package exercicio9;

public class TesteTransferencia {
    public static void main(String[] args) {
        ContaBancaria c = new ContaBancaria();
        try {
            c.transferir(0);
        } catch (TransferenciaInvalidaException e) {
            System.out.println("Erro. " + e.getMessage());
        }
    }
}
