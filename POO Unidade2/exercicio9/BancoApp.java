package exercicio9;

import java.util.Scanner;

public class BancoApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ContaCorrente cc = new ContaCorrente(111110, 125.0, 250.0);
        ContaPoupanca cp = new ContaPoupanca(111111, 50.0, 0.065);

        int opcao;
        do {
            System.out.println("\n****** MENU BANCO ******");
            System.out.println("1 - Depositar na conta corrente (CC)");
            System.out.println("2 - Sacar na conta corrente (CC)");
            System.out.println("3 - Ver Conta Corrente (CC)");
            System.out.println("4 - Ver Rendimento da Conta Corrente (CC)"); 
            System.out.println("5 - Depositar na conta poupança (CP)");
            System.out.println("6 - Sacar na conta poupança (CP)");
            System.out.println("7 - Ver Rendimento da conta poupança (CP)");
            System.out.println("8 - Ver conta poupança (CP)");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");
            opcao = sc.nextInt();

            switch (opcao) {
                case 1 -> {
                    System.out.print("Valor do depósito: ");
                    double valor = sc.nextDouble();
                    cc.depositar(valor);
                }
                case 2 -> {
                    System.out.print("Valor do saque: ");
                    double valor = sc.nextDouble();
                    cc.sacar(valor);
                }
                case 3 -> cc.exibirDados();
                case 4 -> cc.aplicarJuros(); 
                case 5 -> {
                    System.out.print("Valor do depósito: ");
                    double valor = sc.nextDouble();
                    cp.depositar(valor);
                }
                case 6 -> {
                    System.out.print("Valor do saque: ");
                    double valor = sc.nextDouble();
                    cp.sacar(valor);
                }
                case 7 -> cp.aplicarJuros(); 
                case 8 -> cp.exibirDados();
                case 0 -> System.out.println("Saindo do sistema...");
                default -> System.out.println("Opção inválida!");
            }

        } while (opcao != 0);

        sc.close();
    }
}
