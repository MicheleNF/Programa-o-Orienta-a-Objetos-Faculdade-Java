package exercicio4;

import java.util.ArrayList;
import java.util.Scanner;

public class AppCarros {
    static ArrayList<Veiculo> veiculos = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main (String[] args) {
        menu();
    }

    public static void menu() {
        while (true) {
            System.out.println("\n****** MENU *******");
            System.out.println("1. Adicionar veículo");
            System.out.println("2. Listar veículos");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");
            String escolha = sc.nextLine();

            switch (escolha) {
                case "1":
                    adicionarVeiculo();
                    break;
                case "2":
                    listarVeiculos();
                    break;
                case "0":
                    System.out.println("Saindo...");
                    return;
                default:
                    System.out.println("Opção inválida.");
            }
        }
    }

    public static void adicionarVeiculo() {
        System.out.print("Deseja adicionar Carro ou Moto? ");
        String tipo = sc.nextLine().toLowerCase();

        System.out.print("Modelo: ");
        String modelo = sc.nextLine();
        System.out.print("Ano: ");
        int ano = Integer.parseInt(sc.nextLine());

        if (tipo.equals("carro")) {
            System.out.print("Nome do carro: ");
            String nome = sc.nextLine();
            System.out.print("Número de portas: ");
            int portas = Integer.parseInt(sc.nextLine());
            System.out.print("Cor: ");
            String cor = sc.nextLine();

            veiculos.add(new Carro(modelo, ano, nome, portas, cor));

        } else if (tipo.equals("moto")) {
            System.out.print("Nome da moto: ");
            String nome = sc.nextLine();
            System.out.print("Cor: ");
            String cor = sc.nextLine();

            veiculos.add(new Moto(modelo, ano, nome, cor));

        } else {
            System.out.println("Tipo inválido.");
        }
    }

    public static void listarVeiculos() {
        if (veiculos.isEmpty()) {
            System.out.println("Nenhum veículo cadastrado.");
            return;
        }

        System.out.println("\n****** LISTA DE VEÍCULOS ******");
        for (int i = 0; i < veiculos.size(); i++) {
            System.out.println("\nVeículo " + (i + 1));
            veiculos.get(i).imprimirInformacoes();
        }

        System.out.print("\nDeseja alterar algum veículo? (s/n) ");
        String alterar = sc.nextLine().toLowerCase();
        if (alterar.equals("s")) {
            alterarVeiculo();
        }
    }

    public static void alterarVeiculo() {
        System.out.print("Digite o número do veículo que deseja alterar: ");
        int indice = Integer.parseInt(sc.nextLine()) - 1;

        if (indice >= 0 && indice < veiculos.size()) {
            Veiculo veiculo = veiculos.get(indice);

            System.out.print("Novo modelo (" + veiculo.getModelo() + "): ");
            String novoModelo = sc.nextLine();
            if (!novoModelo.isEmpty()) veiculo.setModelo(novoModelo);

            System.out.print("Novo ano (" + veiculo.getAno() + "): ");
            String novoAno = sc.nextLine();
            if (!novoAno.isEmpty()) veiculo.setAno(Integer.parseInt(novoAno));

            if (veiculo instanceof Carro) {
                Carro carro = (Carro) veiculo;

                System.out.print("Novo nome (" + carro.getNome() + "): ");
                String novoNome = sc.nextLine();
                if (!novoNome.isEmpty()) carro.setNome(novoNome);

                System.out.print("Novo número de portas (" + carro.getPortas() + "): ");
                String portas = sc.nextLine();
                if (!portas.isEmpty()) carro.setPortas(Integer.parseInt(portas));

                System.out.print("Nova cor (" + carro.getCor() + "): ");
                String novaCor = sc.nextLine();
                if (!novaCor.isEmpty()) carro.setCor(novaCor);

            } else if (veiculo instanceof Moto) {
                Moto moto = (Moto) veiculo;

                System.out.print("Novo nome (" + moto.getNome() + "): ");
                String novoNome = sc.nextLine();
                if (!novoNome.isEmpty()) moto.setNome(novoNome);

                System.out.print("Nova cor (" + moto.getCor() + "): ");
                String novaCor = sc.nextLine();
                if (!novaCor.isEmpty()) moto.setCor(novaCor);
            }

            System.out.println("Veículo alterado com sucesso!");
        } else {
            System.out.println("Veículo não encontrado.");
        }
    }
}