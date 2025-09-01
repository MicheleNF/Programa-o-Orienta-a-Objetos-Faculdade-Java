import java.util.ArrayList;
import java.util.Scanner;

public class Pessoa {
    String nome;
    int idade;

    public Pessoa(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
    }

    public void cumprimentar() {
        System.out.println("Seja bem-vindo(a) ao nosso evento TECH, " + nome + "! Aproveite todas as novidades na área.");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Pessoa> convidados = new ArrayList<>();

        int opcao;
        do {
            System.out.println("\n****** MENU EVENTO TECH ******");
            System.out.println("1 - Cadastrar convidado");
            System.out.println("2 - Ver lista de convidados");
            System.out.println("3 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();
            sc.nextLine(); 

            switch (opcao) {
                case 1:
                    System.out.print("Nome Completo: ");
                    String nome = sc.nextLine();
                    System.out.print("Idade: ");
                    int idade = sc.nextInt();
                    sc.nextLine();

                    Pessoa p = new Pessoa(nome, idade);
                    convidados.add(p);

                    p.cumprimentar();
                    break;

                case 2:
                    System.out.println("****** Lista de Convidados ******");
                    if (convidados.isEmpty()) {
                        System.out.println("Nenhum convidado cadastrado ainda.");
                    } else {
                        for (Pessoa pessoa : convidados) {
                            System.out.println("- " + pessoa.nome + " (" + pessoa.idade + " anos)");
                        }
                    }
                    break;

                case 3:
                    System.out.println("Saindo... Obrigado por usar o nosso sistema!");
                    break;

                default:
                    System.out.println("Opção inválida, tente novamente.");
            }

        } while (opcao != 3);

        sc.close();
    }
}
