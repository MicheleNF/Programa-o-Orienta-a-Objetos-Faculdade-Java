package exercicio6;

import java.util.ArrayList;
import java.util.Locale;
import java.util.Scanner;

public class EcommerceApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.US); 
        ArrayList<Produto> produtos = new ArrayList<>();

        System.out.println("****** Bem vindo ao Sistema ******");

        String continuar;
        do {
            System.out.print("Digite o nome do produto: ");
            String nome = sc.nextLine();

            System.out.print("Digite o preço do produto: R$");
            while (!sc.hasNextDouble()) { 
                System.out.println("Entrada inválida! Por favor, digite um número válido para o preço.");
                sc.next(); 
            }
            double preco = sc.nextDouble();

            Produto produto = new Produto(nome, preco); 

            System.out.print("Digite o desconto (%): ");
            while (!sc.hasNextDouble()) { 
                System.out.println("Entrada inválida! Por favor, digite um número válido para o desconto.");
                sc.next(); 
            }
            double desconto = sc.nextDouble();

            produtos.add(produto);

            System.out.println("\n=== DETALHES DO PRODUTO ===");
            produto.exibirDetalhes();
            System.out.println("Preço com desconto: R$ " + produto.calcularPrecoComDesconto(desconto));

            sc.nextLine();
            System.out.print("\nDeseja adicionar outro produto? (s/n): ");
            continuar = sc.nextLine();

        } while (continuar.equalsIgnoreCase("s"));

        System.out.println("\n=== TODOS OS PRODUTOS CADASTRADOS ===");
        for (Produto p : produtos) { 
            p.exibirDetalhes();
        }

        sc.close();
    }
}
