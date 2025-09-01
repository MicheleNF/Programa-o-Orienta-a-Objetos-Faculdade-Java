package exercicio9;

public abstract class ContaBancaria {
    protected int numeroConta;
    protected double saldo;

    public ContaBancaria(int numeroConta, double saldoInicial) {
        this.numeroConta = numeroConta;
        this.saldo = saldoInicial;
    }

    public int getNumeroConta() {
        return numeroConta;
    }

    public double getSaldo() {
        return saldo;
    }

    public void depositar(double valor) {
        if (valor > 0) {
            saldo += valor;
            System.out.println("Depósito realizado com sucesso! Novo saldo: R$ " + saldo);
        } else {
            System.out.println("Valor inválido para depósito.");
        }
    }

    public abstract void sacar(double valor);

    public abstract void aplicarJuros();

    public void exibirDados() {
        System.out.println("Conta: " + numeroConta + " | Saldo: R$ " + saldo);
    }
}
