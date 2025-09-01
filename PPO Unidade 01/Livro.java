import java.util.ArrayList;
import java.util.Scanner;

public class Livro {
    String titulo;
    String autor;
    int numeroPaginas;

    public Livro(String titulo, String autor, int numeroPaginas) {
        this.titulo = titulo;
        this.autor = autor;
        this.numeroPaginas = numeroPaginas;
    }

    public void exibirDetalhes() {
        System.out.println("\nTítulo: " + titulo);
        System.out.println("Autor: " + autor);
        System.out.println("Número de páginas: " + numeroPaginas);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Livro> biblioteca = new ArrayList<>();
        int opcao;

        do {
            System.out.println("\n****** BIBLIOTECA DIGITAL ******");
            System.out.println("1 - Cadastrar um novo livro");
            System.out.println("2 - Mostrar livros cadastrados");
            System.out.println("3 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();
            sc.nextLine(); 

            switch (opcao) {
                case 1:
                    System.out.print("\nTítulo do livro: ");
                    String titulo = sc.nextLine();

                    System.out.print("Autor do livro: ");
                    String autor = sc.nextLine();

                    System.out.print("Número de páginas: ");
                    int paginas = sc.nextInt();
                    sc.nextLine();

                    Livro l = new Livro(titulo, autor, paginas);
                    biblioteca.add(l);

                    System.out.println("Livro cadastrado com sucesso!");
                    break;

                case 2:
                    System.out.println("\n****** Lista de Livros ******");
                    if (biblioteca.isEmpty()) {
                        System.out.println("Nenhum livro cadastrado ainda.");
                    } else {
                        for (Livro livro : biblioteca) {
                            livro.exibirDetalhes();
                        }
                    }
                    break;

                case 3:
                    System.out.println("Encerrando o sistema da biblioteca.");
                    break;

                default:
                    System.out.println("Opção inválida! Tente novamente.");
            }

        } while (opcao != 3);

        sc.close();
    }
}
