package exercicio10;

import java.util.ArrayList;
import java.util.Scanner;

public class AppAutenticacao {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<Autenticavel> usuarios = new ArrayList<>();
        usuarios.add(new Usuario("Michele", "senha123"));
        usuarios.add(new Administrador("Admin", "admin123"));

        System.out.println("****** Sistema de Autenticação ******");
        System.out.print("Digite seu nome: ");
        String nome = sc.nextLine();

        System.out.print("Digite sua senha: ");
        String senha = sc.nextLine();

        boolean autenticado = false;

        for (Autenticavel u : usuarios) {
            if (u.getNome().equalsIgnoreCase(nome) && u.autenticar(senha)) {
                System.out.println("Bem-vindo, " + u.getNome() + ". Autenticação bem-sucedida!");
                autenticado = true;
                break;
            }
        }

        if (!autenticado) {
            System.out.println("Falha na autenticação! Usuário ou senha incorretos.");
        }

        sc.close();
    }
}
