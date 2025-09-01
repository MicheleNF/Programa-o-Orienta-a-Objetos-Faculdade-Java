package exercicio9;

public class ContaCorrente extends ContaBancaria {
    private double limiteChequeEspecial;

    public ContaCorrente(int numeroConta, double saldoInicial, double limiteChequeEspecial) {
        super(numeroConta, saldoInicial);
        this.limiteChequeEspecial = limiteChequeEspecial;
    }

    @Override
    public void sacar(double valor) {
        double jurosSaque = valor * 0.05; 
        if (valor <= saldo) {
            saldo -= valor + jurosSaque;
            System.out.println("Saque realizado! Juros de R$ " + jurosSaque + " aplicado. Saldo atual: R$ " + saldo);
        } else if (valor <= saldo + limiteChequeEspecial) {
            double usadoCheque = valor - saldo;
            double jurosCheque = usadoCheque * 0.10; 
            saldo = 0 - usadoCheque - jurosCheque;
            System.out.println("Saque com uso do cheque especial! Juros de R$ " + jurosCheque + " aplicado. Saldo atual: R$ " + saldo);
        } else {
            System.out.println("Saldo insuficiente para saque!");
        }
    }

    @Override
    public void aplicarJuros() {
        double juros = saldo * 0.15; 
        saldo += juros;
        System.out.println("Rendimento aplicado na Conta Corrente! Juros de R$ " + juros + " aplicado. Novo saldo: R$ " + saldo);
    }

    @Override
    public void exibirDados() {
        System.out.println("Conta Corrente: " + numeroConta + " | Saldo: R$ " + saldo + " | Cheque Especial: R$ " + limiteChequeEspecial);
    }
}
