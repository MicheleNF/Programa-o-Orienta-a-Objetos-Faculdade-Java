package exercicio3;

public class ContaCorrente extends ContaBancaria {
    private double limiteChequeEspecial;

    public ContaCorrente(int numeroConta, double saldoInicial, double limiteChequeEspecial) {
        super(numeroConta, saldoInicial);
        this.limiteChequeEspecial = limiteChequeEspecial;
    }

    @Override
    public void sacar(double valor) {
        if (valor <= saldo + limiteChequeEspecial) {
            saldo -= valor;
            System.out.println("Saque realizado! Saldo atual: R$ " + saldo);
        } else {
            System.out.println("Saldo insuficiente para saque!");
        }
    }

    @Override
    public void exibirDados() {
        System.out.println("Conta Corrente: " + numeroConta + " | Saldo: R$ " + saldo + " | Cheque Especial: R$ " + limiteChequeEspecial);
    }
}
