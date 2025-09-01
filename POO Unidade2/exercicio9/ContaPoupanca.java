package exercicio9;

public class ContaPoupanca extends ContaBancaria {
    private double taxaRendimento;

    public ContaPoupanca(int numeroConta, double saldoInicial, double taxaRendimento) {
        super(numeroConta, saldoInicial);
        this.taxaRendimento = taxaRendimento;
    }

    @Override
    public void sacar(double valor) {
        double jurosSaque = valor * 0.02; 
        if (valor <= saldo) {
            saldo -= valor + jurosSaque;
            System.out.println("Saque realizado! Juros de R$ " + jurosSaque + " aplicado. Saldo atual: R$ " + saldo);
        } else {
            System.out.println("Saldo insuficiente para saque!");
        }
    }

    @Override
    public void aplicarJuros() {
        saldo += saldo * taxaRendimento;
        System.out.println("Rendimento aplicado na Conta Poupança! Novo saldo: R$ " + saldo);
    }

    @Override
    public void exibirDados() {
        System.out.println("Conta Poupança: " + numeroConta + " | Saldo: R$ " + saldo + " | Taxa Rendimento: " + (taxaRendimento * 100) + "%");
    }
}
