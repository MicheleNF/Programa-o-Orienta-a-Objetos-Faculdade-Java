package exercicio7;
class Conta {
    private double saldo = 100;

    public void sacar(double valor) throws SaldoInsuficienteException {
        if (valor > saldo) {
            throw new SaldoInsuficienteException("Saldo insuficiente! Saldo atual: " + saldo);
        }
        saldo -= valor;
        System.out.println("Saque realizado. Novo saldo: " + saldo);
    }
}