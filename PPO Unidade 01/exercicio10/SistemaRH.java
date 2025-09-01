package exercicio10;

import java.util.ArrayList;
import java.util.Scanner;


public class SistemaRH {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Funcionario> funcionarios = new ArrayList<>();
        int opcao;

        do {
            System.out.println("\n=== Menu do Sistema RH ===");
            System.out.println("1 - Adicionar funcionário");
            System.out.println("2 - Remover funcionário");
            System.out.println("3 - Listar/Alterar funcionários");
            System.out.println("4 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();
            sc.nextLine(); // limpar buffer

            switch (opcao) {
                case 1:
                    System.out.print("Nome: ");
                    String nome = sc.nextLine();
                    System.out.print("Cargo: ");
                    String cargo = sc.nextLine();
                    System.out.print("Salário: ");
                    double salario = sc.nextDouble();
                    sc.nextLine();
                    funcionarios.add(new Funcionario(nome, cargo, salario));
                    System.out.println("Funcionário adicionado!");
                    break;

                case 2:
                    if (funcionarios.isEmpty()) {
                        System.out.println("Nenhum funcionário cadastrado.");
                        break;
                    }
                    System.out.println("Funcionários:");
                    for (int i = 0; i < funcionarios.size(); i++) {
                        System.out.println((i + 1) + " - " + funcionarios.get(i));
                    }
                    System.out.print("Informe o número do funcionário a remover: ");
                    int numRemover = sc.nextInt();
                    sc.nextLine();
                    if (numRemover > 0 && numRemover <= funcionarios.size()) {
                        funcionarios.remove(numRemover - 1);
                        System.out.println("Funcionário removido!");
                    } else {
                        System.out.println("Número inválido!");
                    }
                    break;

                case 3:
                    if (funcionarios.isEmpty()) {
                        System.out.println("Nenhum funcionário cadastrado.");
                        break;
                    }

                    System.out.println("\nLista de funcionários:");
                    for (int i = 0; i < funcionarios.size(); i++) {
                        System.out.println((i + 1) + " - " + funcionarios.get(i));
                    }

                    System.out.print("\nDeseja alterar algum funcionário? (s/n): ");
                    String alterar = sc.nextLine();
                    if (alterar.equalsIgnoreCase("s")) {
                        System.out.print("Informe o número do funcionário: ");
                        int numAlterar = sc.nextInt();
                        sc.nextLine();
                        if (numAlterar > 0 && numAlterar <= funcionarios.size()) {
                            Funcionario fAlterar = funcionarios.get(numAlterar - 1);

                            System.out.println("1 - Alterar nome");
                            System.out.println("2 - Alterar cargo e salário");
                            System.out.println("3 - Dar aumento/reajuste");
                            System.out.print("Escolha a opção: ");
                            int subOpcao = sc.nextInt();
                            sc.nextLine();

                            switch (subOpcao) {
                                case 1:
                                    System.out.print("Novo nome: ");
                                    String novoNome = sc.nextLine();
                                    fAlterar.setNome(novoNome);
                                    System.out.println("Nome atualizado!");
                                    break;

                                case 2:
                                    System.out.print("Novo cargo: ");
                                    String novoCargo = sc.nextLine();
                                    fAlterar.setCargo(novoCargo);
                                    System.out.print("Deseja alterar o salário para o novo cargo? (s/n): ");
                                    String mudaSalario = sc.nextLine();
                                    if (mudaSalario.equalsIgnoreCase("s")) {
                                        System.out.print("Informe o novo salário: ");
                                        double novoSalario = sc.nextDouble();
                                        sc.nextLine();
                                        fAlterar.setSalario(novoSalario);
                                        System.out.println("Cargo e salário atualizados!");
                                    } else {
                                        System.out.println("Cargo atualizado, salário mantido.");
                                    }
                                    break;

                                case 3:
                                    System.out.print("Informe a porcentagem de aumento: ");
                                    double percentual = sc.nextDouble();
                                    sc.nextLine();
                                    fAlterar.aplicarAumento(percentual);
                                    System.out.println("Salário atualizado: R$ " + String.format("%.2f", fAlterar.getSalario()));
                                    break;

                                default:
                                    System.out.println("Opção inválida!");
                            }

                        } else {
                            System.out.println("Número inválido!");
                        }
                    }
                    break;

                case 4:
                    System.out.println("Saindo do sistema...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 4);

        sc.close();
    }
}