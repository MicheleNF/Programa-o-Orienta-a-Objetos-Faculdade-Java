package exercicio7;

import java.util.Scanner;

public class AppFormas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\n****** MENU FORMAS GEOMÉTRICAS ******");
            System.out.println("1. Círculo");
            System.out.println("2. Retângulo");
            System.out.println("3. Triângulo");
            System.out.println("0. Sair");
            System.out.print("Escolha uma forma: ");
            opcao = sc.nextInt();

            switch (opcao) {
                case 1:
                    System.out.print("Digite o raio do círculo: ");
                    double raio = sc.nextDouble();
                    FormaGeometrica c = new Circulo(raio);
                    System.out.println("Área: " + c.calcularArea());
                    System.out.println("Perímetro: " + c.calcularPerimetro());
                    break;

                case 2:
                    System.out.print("Digite a largura do retângulo: ");
                    double largura = sc.nextDouble();
                    System.out.print("Digite a altura do retângulo: ");
                    double altura = sc.nextDouble();
                    FormaGeometrica r = new Retangulo(largura, altura);
                    System.out.println("Área: " + r.calcularArea());
                    System.out.println("Perímetro: " + r.calcularPerimetro());
                    break;

                case 3:
                    System.out.print("Digite a base do triângulo: ");
                    double base = sc.nextDouble();
                    System.out.print("Digite a altura do triângulo: ");
                    double alt = sc.nextDouble();
                    System.out.print("Digite o lado 1: ");
                    double l1 = sc.nextDouble();
                    System.out.print("Digite o lado 2: ");
                    double l2 = sc.nextDouble();
                    System.out.print("Digite o lado 3: ");
                    double l3 = sc.nextDouble();
                    FormaGeometrica t = new Triangulo(base, alt, l1, l2, l3);
                    System.out.println("Área: " + t.calcularArea());
                    System.out.println("Perímetro: " + t.calcularPerimetro());
                    break;

                case 0:
                    System.out.println("Saindo...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);

        sc.close();
    }
}
