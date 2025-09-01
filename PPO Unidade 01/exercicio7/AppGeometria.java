package exercicio7;

import java.util.Scanner;

public class AppGeometria {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\n****** APLICATIVO EDUCATIVO SOBRE GEOMETRIA ******");
            System.out.println("1 - Deseja descobrir o que é Geometria?");
            System.out.println("2 - O que é um Triângulo?");
            System.out.println("3 - Deseja calcular área de um Triângulo?");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();

            switch (opcao) {
                case 1:
                    System.out.println("\nGeometria é uma ciência que se dedica a estudar as medidas das formas de figuras planas ou espaciais, bem como sobre a posição relativa das figuras no espaço e suas propriedades.");
                    break;

                case 2:
                    System.out.println("\nO triângulo é uma figura geométrica plana formada por três lados. Ele pode ser de diferentes tipos, como equilátero, isósceles, escaleno ou retângulo. Indepedentemente do tipo, sua área é calculada pela fórmula: (base * altura) / 2");
                    break;

                case 3:
                    System.out.print("\nDigite a base do triângulo: ");
                    double base = sc.nextDouble();
                    System.out.print("Digite a altura do triângulo: ");
                    double altura = sc.nextDouble();

                    Triangulo t = new Triangulo(base, altura);
                    System.out.println("A área do triângulo é: " + t.calcularArea());
                    break;

                case 0:
                    System.out.println("\nObrigado por usar o aplicativo educativo de Geometria!");
                    break;

                default:
                    System.out.println("\nOpção inválida. Tente novamente.");
            }

        } while (opcao != 0);

        sc.close();
    }
}
