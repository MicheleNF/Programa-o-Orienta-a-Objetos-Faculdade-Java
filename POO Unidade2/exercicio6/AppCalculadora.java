package exercicio6;

import java.util.Scanner;

public class AppCalculadora {
    static Scanner sc = new Scanner(System.in);
    static Calculadora calc = new Calculadora();

    public static void main(String[] args) {
        menu();
    }

    public static void menu() {
        while (true) {
            System.out.println("\n****** CALCULADORA *******");
            System.out.println("1. Somar");
            System.out.println("2. Subtrair");
            System.out.println("3. Multiplicar");
            System.out.println("4. Dividir");
            System.out.println("5. Sair");
            System.out.print("Escolha a operação: ");

            String opcao = sc.nextLine();

            switch (opcao) {
                case "1":
                    realizarOperacao("somar");
                    break;
                case "2":
                    realizarOperacao("subtrair");
                    break;
                case "3":
                    realizarOperacao("multiplicar");
                    break;
                case "4":
                    realizarOperacao("dividir");
                    break;
                case "5":
                    System.out.println("Saindo...");
                    return;
                default:
                    System.out.println("Opção inválida!");
            }
        }
    }

    public static void realizarOperacao(String operacao) {
        System.out.print("Digite o primeiro número: ");
        String entrada1 = sc.nextLine();
        System.out.print("Digite o segundo número: ");
        String entrada2 = sc.nextLine();

        try {
            // Detecta automaticamente se é inteiro ou decimal
            if (entrada1.contains(".") || entrada2.contains(".")) {
                double n1 = Double.parseDouble(entrada1);
                double n2 = Double.parseDouble(entrada2);
                double resultado = calcularDouble(n1, n2, operacao);
                System.out.println("Resultado: " + resultado);
            } else {
                int n1 = Integer.parseInt(entrada1);
                int n2 = Integer.parseInt(entrada2);
                int resultado = calcularInt(n1, n2, operacao);
                System.out.println("Resultado: " + resultado);
            }
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private static int calcularInt(int a, int b, String operacao) {
        switch (operacao) {
            case "somar": return calc.somar(a, b);
            case "subtrair": return calc.subtrair(a, b);
            case "multiplicar": return calc.multiplicar(a, b);
            case "dividir": return calc.dividir(a, b);
            default: throw new IllegalArgumentException("Operação inválida!");
        }
    }

    private static double calcularDouble(double a, double b, String operacao) {
        switch (operacao) {
            case "somar": return calc.somar(a, b);
            case "subtrair": return calc.subtrair(a, b);
            case "multiplicar": return calc.multiplicar(a, b);
            case "dividir": return calc.dividir(a, b);
            default: throw new IllegalArgumentException("Operação inválida!");
        }
    }
}
