package exercicio9;

class ContaBancaria {
    private double saldo = 500;

    public void transferir(double valor) throws TransferenciaInvalidaException {
        if (valor <= 0) {
            throw new TransferenciaInvalidaException("Transferência deve ser maior que zero!");
        }
        saldo -= valor;
        System.out.println("Transferência realizada. Saldo: " + saldo);
    }
}
