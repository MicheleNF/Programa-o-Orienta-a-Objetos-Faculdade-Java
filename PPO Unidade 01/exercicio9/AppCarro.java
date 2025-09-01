package exercicio9;

import java.util.ArrayList;
import java.util.Scanner;


public class AppCarro {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Carro> carros = new ArrayList<>();
        int opcao;

        do {
            System.out.println("\n===== MENU CARRO =====");
            System.out.println("1 - Adicionar Carro");
            System.out.println("2 - Ligar Carro");
            System.out.println("3 - Desligar Carro");
            System.out.println("4 - Acelerar Carro");
            System.out.println("5 - Listar Carros");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();
            sc.nextLine(); 

            switch (opcao) {
                case 1:
                    System.out.print("Digite a marca do carro: ");
                    String marca = sc.nextLine();
                    System.out.print("Digite o modelo do carro: ");
                    String modelo = sc.nextLine();
                    System.out.print("Digite o ano do carro: ");
                    int ano = sc.nextInt();
                    sc.nextLine(); 
                    carros.add(new Carro(marca, modelo, ano));
                    System.out.println("Carro cadastrado: " + marca + " " + modelo + " (" + ano + ")");
                    break;

                case 2:
                case 3:
                case 4:
                    if (carros.isEmpty()) {
                        System.out.println("Nenhum carro cadastrado ainda.");
                        break;
                    }

                   
                    System.out.println("Escolha o carro pelo número:");
                    for (int i = 0; i < carros.size(); i++) {
                        System.out.println(i + " - " + carros.get(i).getInfo());
                    }
                    int escolha = sc.nextInt();
                    sc.nextLine(); 

                    if (escolha < 0 || escolha >= carros.size()) {
                        System.out.println("Opção inválida.");
                        break;
                    }

                    Carro carroSelecionado = carros.get(escolha);

                    if (opcao == 2) carroSelecionado.ligar();
                    if (opcao == 3) carroSelecionado.desligar();
                    if (opcao == 4) carroSelecionado.acelerar();
                    break;

                case 5:
                    if (carros.isEmpty()) {
                        System.out.println("Nenhum carro cadastrado ainda.");
                    } else {
                        System.out.println("Carros cadastrados:");
                        for (Carro c : carros) {
                            System.out.println("- " + c.getInfo());
                        }
                    }
                    break;

                case 0:
                    System.out.println("Encerrando o programa. Até logo!");
                    break;

                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }

        } while (opcao != 0);

        sc.close();
    }
}
