package exercicio3;

public class ContaPoupanca extends ContaBancaria {
    private double taxaRendimento;

    public ContaPoupanca(int numeroConta, double saldoInicial, double taxaRendimento) {
        super(numeroConta, saldoInicial);
        this.taxaRendimento = taxaRendimento;
    }

    @Override
    public void sacar(double valor) {
        if (valor <= saldo) {
            saldo -= valor;
            System.out.println("Saque realizado! Saldo atual: R$ " + saldo);
        } else {
            System.out.println("Saldo insuficiente para saque!");
        }
    }

    public void aplicarRendimento() {
        saldo += saldo * taxaRendimento;
        System.out.println("Rendimento aplicado! Novo saldo: R$ " + saldo);
    }

    @Override
    public void exibirDados() {
        System.out.println("Conta Poupança: " + numeroConta + " | Saldo: R$ " + saldo + " | Taxa Rendimento: " + (taxaRendimento * 100) + "%");
    }
}
