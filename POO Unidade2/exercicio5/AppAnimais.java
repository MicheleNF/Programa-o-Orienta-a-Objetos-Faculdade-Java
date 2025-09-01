package exercicio5;

import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Scanner;

public class AppAnimais {
    static ArrayList<Animal> animais = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        menu();
    }

    public static String removerAcentos(String texto) {
        return Normalizer.normalize(texto, Normalizer.Form.NFD)
                         .replaceAll("[^\\p{ASCII}]", "");
    }

    public static void menu() {
        while (true) {
            System.out.println("\n****** MENU *******");
            System.out.println("1. Adicionar animal");
            System.out.println("2. Listar animais");
            System.out.println("3. Remover animal");
            System.out.println("4. Emitir som dos animais");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");
            String opcao = sc.nextLine();

            switch (opcao) {
                case "1":
                    adicionarAnimal();
                    break;
                case "2":
                    listarAnimais();
                    break;
                case "3":
                    removerAnimal();
                    break;
                case "4":
                    emitirSomAnimais();
                    break;
                case "0":
                    System.out.println("Saindo...");
                    return;
                default:
                    System.out.println("Opção inválida!");
            }
        }
    }

    public static void adicionarAnimal() {
        System.out.print("Deseja adicionar ave, peixe ou mamifero? ");
        String tipo = removerAcentos(sc.nextLine().toLowerCase());

        System.out.print("Nome: ");
        String nome = sc.nextLine();
        System.out.print("Idade - informe em meses: ");
        int idadeMeses = Integer.parseInt(sc.nextLine());
        System.out.print("Qual som esse animal faz? ");
        String som = sc.nextLine();

        if (tipo.equals("ave")) {
            System.out.print("A ave voa? (s/n): ");
            boolean voa = sc.nextLine().toLowerCase().equals("s");
            animais.add(new Ave(nome, idadeMeses, voa, som));

        } else if (tipo.equals("peixe")) {
            System.out.print("Tipo de água (Doce/Salgada): ");
            String tipoAgua = sc.nextLine();
            animais.add(new Peixe(nome, idadeMeses, tipoAgua, som));

        } else if (tipo.equals("mamifero")) {
            System.out.print("Tipo de alimentação (carnivoro/herbivoro/onivoro): ");
            String alimento = removerAcentos(sc.nextLine());
            animais.add(new Mamifero(nome, idadeMeses, alimento, som));

        } else {
            System.out.println("Tipo inválido!");
        }
    }

    public static void listarAnimais() {
        if (animais.isEmpty()) {
            System.out.println("Nenhum animal cadastrado.");
            return;
        }

        for (int i = 0; i < animais.size(); i++) {
        Animal a = animais.get(i);
        System.out.println((i + 1) + ". " + a.caracteristicas() + ", Som: " + a.getSom());
    }
    }

    public static void removerAnimal() {
        listarAnimais();
        if (animais.isEmpty()) return;

        System.out.print("Digite o número do animal que deseja remover: ");
        int indice = Integer.parseInt(sc.nextLine()) - 1;

        if (indice >= 0 && indice < animais.size()) {
            animais.remove(indice);
            System.out.println("Animal removido com sucesso!");
        } else {
            System.out.println("Número inválido.");
        }
    }

    public static void emitirSomAnimais() {
    if (animais.isEmpty()) {
        System.out.println("Nenhum animal cadastrado.");
        return;
    }

    System.out.println("1. Emitir som de todos os animais");
    System.out.println("2. Emitir som de um animal específico");
    System.out.print("Escolha: ");
    String opcao = sc.nextLine();

    if (opcao.equals("1")) {
        for (Animal a : animais) {
            a.emitirSom();
        }
    } else if (opcao.equals("2")) {
        System.out.println("Lista de animais:");
        for (int i = 0; i < animais.size(); i++) {
            System.out.println((i + 1) + ". " + animais.get(i).getNome());
        }
        System.out.print("Digite o número do animal: ");
        int indice = Integer.parseInt(sc.nextLine()) - 1;
        if (indice >= 0 && indice < animais.size()) {
            animais.get(indice).emitirSom();
        } else {
            System.out.println("Número inválido.");
        }
    } else {
        System.out.println("Opção inválida!");
    }
}
}