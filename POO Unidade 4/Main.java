import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Main {
    private static List<Carro> carros = new ArrayList<>();
    private static List<Moto> motos = new ArrayList<>();
    private static List<Van> vans = new ArrayList<>();
    private static List<Pessoa> clientes = new ArrayList<>();
    private static List<Venda> vendas = new ArrayList<>();

    public static void main(String[] args) {
        popularDadosIniciais();

        Scanner scanner = new Scanner(System.in);
        int escolha = 0;
        do {
            try {
                System.out.println("\n****** Menu Concessionaria ******");
                System.out.println("1 - Exibir Veículos");
                System.out.println("2 - Cadastrar Veículo");
                System.out.println("3 - Vender Veículo");
                System.out.println("4 - Cadastrar Cliente");
                System.out.println("5 - Exibir Clientes");
                System.out.println("6 - Sugerir Veículo para Cliente");
                System.out.println("7 - Gerar Relatório de Vendas");
                System.out.println("8 - Alterar Preço de Veículo");
                System.out.println("0 - Sair");
                System.out.print("Escolha uma opção: ");
                escolha = scanner.nextInt();
                scanner.nextLine();
                System.out.println();

                switch (escolha) {
                    case 1:
                        exibirVeiculosUnificado();
                        break;
                    case 2:
                        cadastrarVeiculo(scanner);
                        break;
                    case 3:
                        venderVeiculo(scanner);
                        break;
                    case 4:
                        cadastrarCliente(scanner);
                        break;
                    case 5:
                        exibirClientesUnificado();
                        break;
                    case 6:
                        sugerirVeiculo(scanner);
                        break;
                    case 7:
                        gerarRelatorio();
                        break;
                    case 8:
                        alterarPrecoVeiculo(scanner);
                        break;
                    case 0:
                        System.out.println("Fechando o programa...");
                        break;
                    default:
                        System.out.println("Opção inválida. Tente novamente.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Erro: Entrada inválida. Certifique-se de inserir os dados corretamente!");
                scanner.nextLine();
            } catch (ClienteNaoEncontradoException | VeiculoNaoEncontradoException e) {
                System.out.println("Erro: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Erro desconhecido: " + e.getMessage());
            }
        } while (escolha != 0);

        scanner.close();
    }

    private static void popularDadosIniciais() {
        // Criando veículos com o novo construtor (incluindo custoProducao)
        carros.add(new Carro("Chevrolet", "Onix", 2022, "Preto", 70000.00, 4, "Flex", 275, "Hatch", 5, 55000.00));
        carros.add(new Carro("Toyota", "Corolla", 2023, "Branco", 120000.00, 4, "Gasolina", 470, "Sedan", 5, 95000.00));
        
        motos.add(new Moto("Honda", "CB 500F", 2021, "Vermelho", 40000.00, 32000.00, 471, true, "Naked", 2));
        motos.add(new Moto("Yamaha", "MT-07", 2023, "Azul", 55000.00, 45000.00, 689, true, "Naked", 2));
        
        vans.add(new Van("Ford", "Transit", 2020, "Branca", 150000.00, 1500, 15, "Passageiros", 120000.00));
        vans.add(new Van("Mercedes-Benz", "Sprinter", 2021, "Prata", 180000.00, 2000, 18, "Carga", 145000.00));

        // Criando clientes de teste
        clientes.add(new Pessoa("João Silva", 35, "Rua A, 123", "11 98765-4321", "joao.silva@email.com", 1.75, 80.0, 4));
        clientes.add(new Pessoa("Maria Souza", 22, "Rua B, 456", "21 99876-5432", "maria.souza@email.com", 1.65, 60.0, 1));
        clientes.add(new Pessoa("Carlos Lima", 45, "Rua C, 789", "31 97654-3210", "carlos.lima@email.com", 1.85, 95.0, 2));
    }

    private static void exibirClientesUnificado() {
        if (clientes.isEmpty()) {
            System.out.println("Nenhum cliente cadastrado.");
            return;
        }
        System.out.println("### Lista de Clientes Cadastrados ###");
        int i = 1;
        for (Pessoa cliente : clientes) {
            System.out.println("--- Cliente " + (i++) + " ---");
            cliente.exibirInformacoes();
            System.out.println("---------------------------------");
        }
    }

    private static void exibirVeiculosUnificado() {
        if (carros.isEmpty() && motos.isEmpty() && vans.isEmpty()) {
            System.out.println("Nenhum veículo cadastrado na concessionária.");
            return;
        }

        System.out.println("### Veículos Disponíveis ###");

        System.out.println("\n--- Carros ---");
        if (carros.isEmpty()) {
            System.out.println("Nenhum carro disponível.");
        } else {
            carros.forEach(Carro::exibirInformacoes);
        }

        System.out.println("\n--- Motos ---");
        if (motos.isEmpty()) {
            System.out.println("Nenhuma moto disponível.");
        } else {
            motos.forEach(Moto::exibirInformacoes);
        }

        System.out.println("\n--- Vans ---");
        if (vans.isEmpty()) {
            System.out.println("Nenhuma van disponível.");
        } else {
            vans.forEach(Van::exibirInformacoes);
        }
    }

    private static void sugerirVeiculo(Scanner scanner) throws ClienteNaoEncontradoException {
        if (clientes.isEmpty()) {
            throw new ClienteNaoEncontradoException("Não há clientes cadastrados para fazer sugestões.");
        }

        System.out.println("### Sugestão de Veículo por Biotipo do Cliente ###");
        exibirClientesUnificado();
        System.out.print("Escolha o número do cliente: ");
        int clienteIndex = scanner.nextInt() - 1;
        scanner.nextLine();

        if (clienteIndex < 0 || clienteIndex >= clientes.size()) {
            throw new ClienteNaoEncontradoException("Cliente com o índice informado não existe.");
        }

        Pessoa cliente = clientes.get(clienteIndex);
        System.out.println("\nAnalisando o perfil de " + cliente.getNome() + "...");

        List<Veiculo> sugestoes = new ArrayList<>();
        if (cliente.getQuantidadeFamiliares() >= 4) {
            sugestoes.addAll(carros.stream()
                .filter(c -> c.getQuantidadeAssentos() >= 5)
                .collect(Collectors.toList()));
            sugestoes.addAll(vans.stream()
                .filter(v -> v.getQuantidadeAssentos() > 5)
                .collect(Collectors.toList()));
        } else if (cliente.getQuantidadeFamiliares() > 1 && cliente.getIdade() > 25) {
            sugestoes.addAll(carros.stream()
                .filter(c -> c.getQuantidadeAssentos() >= 4)
                .collect(Collectors.toList()));
        } else if (cliente.getIdade() <= 25) {
            sugestoes.addAll(motos.stream()
                .filter(m -> m.getCilindradas() <= 500)
                .collect(Collectors.toList()));
        } else {
            sugestoes.addAll(carros.stream()
                .filter(c -> c.getQuantidadeAssentos() <= 5)
                .collect(Collectors.toList()));
            sugestoes.addAll(motos);
        }

        if (sugestoes.isEmpty()) {
            System.out.println("Não encontramos veículos que se encaixem no perfil do cliente.");
        } else {
            System.out.println("\nSugestões de Veículos para " + cliente.getNome() + ":");
            sugestoes.forEach(Veiculo::exibirInformacoes);
        }
    }

    private static void alterarPrecoVeiculo(Scanner scanner) throws VeiculoNaoEncontradoException, InputMismatchException {
        System.out.println("### Alterar Preço de Veículo ###");
        exibirVeiculosUnificado();

        System.out.print("Escolha o tipo de veículo (1-Carro, 2-Moto, 3-Van): ");
        int tipoVeiculo = scanner.nextInt();
        scanner.nextLine();

        List<? extends Veiculo> listaVeiculos;
        switch (tipoVeiculo) {
            case 1:
                listaVeiculos = carros;
                break;
            case 2:
                listaVeiculos = motos;
                break;
            case 3:
                listaVeiculos = vans;
                break;
            default:
                throw new InputMismatchException("Opção de veículo inválida.");
        }

        if (listaVeiculos.isEmpty()) {
            throw new VeiculoNaoEncontradoException("Nenhum veículo deste tipo para alterar.");
        }

        System.out.println("Veículos disponíveis:");
        for (int i = 0; i < listaVeiculos.size(); i++) {
            System.out.println((i + 1) + " - " + listaVeiculos.get(i).getMarca() + " " + listaVeiculos.get(i).getModelo());
        }

        System.out.print("Escolha o número do veículo para alterar o preço: ");
        int veiculoIndex = scanner.nextInt() - 1;
        scanner.nextLine();

        if (veiculoIndex < 0 || veiculoIndex >= listaVeiculos.size()) {
            throw new VeiculoNaoEncontradoException("Veículo com o índice informado não existe.");
        }

        Veiculo veiculo = listaVeiculos.get(veiculoIndex);

        System.out.print("Digite o novo preço para o veículo: R$");
        double novoPreco = scanner.nextDouble();
        scanner.nextLine();

        veiculo.alterarPreco(novoPreco);
    }

    private static void cadastrarVeiculo(Scanner scanner) {
        try {
            System.out.println("### Cadastro de Veiculo ###");
            System.out.println("Qual novo veículo deseja cadastrar?");
            System.out.println("1 - Carro");
            System.out.println("2 - Moto");
            System.out.println("3 - Van");
            System.out.println("0 - Voltar ao menu");
            int escolha = scanner.nextInt();
            scanner.nextLine();

            if (escolha > 3) {
                throw new InputMismatchException();
            }

            if (escolha == 0) return;

            System.out.print("Digite a marca do veículo: ");
            String marca = scanner.nextLine();
            System.out.print("Digite o modelo do veículo: ");
            String modelo = scanner.nextLine();
            System.out.print("Digite o ano do veículo: ");
            int ano = scanner.nextInt();
            scanner.nextLine();
            System.out.print("Digite a cor do veículo: ");
            String cor = scanner.nextLine();
            System.out.print("Digite o preço de venda do veículo: ");
            double preco = scanner.nextDouble();
            System.out.print("Digite o custo de produção/compra do veículo: ");
            double custoProducao = scanner.nextDouble();
            scanner.nextLine();

            switch (escolha) {
                case 1:
                    System.out.print("Digite o número de portas: ");
                    int nPortas = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Digite o tipo de combustível: ");
                    String tipoCombustivel = scanner.nextLine();
                    System.out.print("Digite a capacidade do porta-malas: ");
                    int capacidadePortaMalas = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Digite o tipo de veículo (Sedan, Hatch, SUV, etc.): ");
                    String tipoVeiculoCarro = scanner.nextLine();
                    System.out.print("Digite a quantidade de assentos: ");
                    int quantidadeAssentosCarro = scanner.nextInt();
                    scanner.nextLine();

                    carros.add(new Carro(marca, modelo, ano, cor, preco, nPortas, tipoCombustivel, capacidadePortaMalas, tipoVeiculoCarro, quantidadeAssentosCarro, custoProducao));
                    System.out.println("Carro cadastrado com sucesso!");
                    break;
                case 2:
                    System.out.print("Digite as cilindradas: ");
                    int cilindradas = scanner.nextInt();
                    scanner.nextLine(); // Limpa o buffer após a leitura do número
                    System.out.print("Possui partida elétrica? (S/N): ");
                    boolean partidaEletrica = scanner.nextLine().equalsIgnoreCase("S");
                    System.out.print("Digite a categoria (Naked, Esportiva, etc.): ");
                    String categoria = scanner.nextLine();
                    System.out.print("Digite a quantidade de assentos: ");
                    int quantidadeAssentosMoto = scanner.nextInt();
                    scanner.nextLine(); // Limpa o buffer após a leitura do número

                    motos.add(new Moto(marca, modelo, ano, cor, preco, custoProducao, cilindradas, partidaEletrica, categoria, quantidadeAssentosMoto));
                    System.out.println("Moto cadastrada com sucesso!");
                    break;
                case 3:
                    System.out.print("Digite a capacidade de carga (kg): ");
                    int capacidadeCarga = scanner.nextInt();
                    scanner.nextLine(); // Limpa o buffer após a leitura do número
                    System.out.print("Digite a quantidade de assentos: ");
                    int quantidadeAssentosVan = scanner.nextInt();
                    scanner.nextLine(); // Limpa o buffer após a leitura do número
                    System.out.print("Digite o tipo de veículo (Passageiros, Carga): ");
                    String tipoVeiculoVan = scanner.nextLine();

                    vans.add(new Van(marca, modelo, ano, cor, preco, capacidadeCarga, quantidadeAssentosVan, tipoVeiculoVan, custoProducao));
                    System.out.println("Van cadastrada com sucesso!");
                    break;
                }
        } catch (InputMismatchException e) {
            System.out.println("Erro: Entrada inválida. Certifique-se de inserir os dados corretamente!");
            scanner.nextLine();
        }
    }
    
    private static void venderVeiculo(Scanner scanner) throws ClienteNaoEncontradoException, VeiculoNaoEncontradoException, InputMismatchException {
        if (clientes.isEmpty()) {
            throw new ClienteNaoEncontradoException("Não há clientes cadastrados para realizar a venda.");
        }
        if (carros.isEmpty() && motos.isEmpty() && vans.isEmpty()) {
            throw new VeiculoNaoEncontradoException("Não há veículos disponíveis para venda.");
        }

        System.out.println("### Venda de Veículo ###");
        exibirClientesUnificado();
        System.out.print("Escolha o número do cliente comprador: ");
        int clienteIndex = scanner.nextInt() - 1;
        scanner.nextLine();
        if (clienteIndex < 0 || clienteIndex >= clientes.size()) {
            throw new ClienteNaoEncontradoException("Cliente com o índice informado não existe.");
        }
        Pessoa comprador = clientes.get(clienteIndex);

        System.out.print("Escolha o tipo de veículo a ser vendido (1-Carro, 2-Moto, 3-Van): ");
        int tipoVeiculo = scanner.nextInt();
        scanner.nextLine();

        Veiculo veiculoParaVenda = null;
        switch (tipoVeiculo) {
            case 1:
                if (carros.isEmpty()) throw new VeiculoNaoEncontradoException("Nenhum carro disponível.");
                System.out.println("--- Carros Disponíveis ---");
                for (int i = 0; i < carros.size(); i++) System.out.println((i + 1) + " - " + carros.get(i).getModelo());
                System.out.print("Escolha o número do carro para venda: ");
                int carroIndex = scanner.nextInt() - 1;
                scanner.nextLine();
                if (carroIndex < 0 || carroIndex >= carros.size()) throw new VeiculoNaoEncontradoException("Carro não encontrado.");
                veiculoParaVenda = carros.remove(carroIndex);
                break;
            case 2:
                if (motos.isEmpty()) throw new VeiculoNaoEncontradoException("Nenhuma moto disponível.");
                System.out.println("--- Motos Disponíveis ---");
                for (int i = 0; i < motos.size(); i++) System.out.println((i + 1) + " - " + motos.get(i).getModelo());
                System.out.print("Escolha o número da moto para venda: ");
                int motoIndex = scanner.nextInt() - 1;
                scanner.nextLine();
                if (motoIndex < 0 || motoIndex >= motos.size()) throw new VeiculoNaoEncontradoException("Moto não encontrada.");
                veiculoParaVenda = motos.remove(motoIndex);
                break;
            case 3:
                if (vans.isEmpty()) throw new VeiculoNaoEncontradoException("Nenhuma van disponível.");
                System.out.println("--- Vans Disponíveis ---");
                for (int i = 0; i < vans.size(); i++) System.out.println((i + 1) + " - " + vans.get(i).getModelo());
                System.out.print("Escolha o número da van para venda: ");
                int vanIndex = scanner.nextInt() - 1;
                scanner.nextLine();
                if (vanIndex < 0 || vanIndex >= vans.size()) throw new VeiculoNaoEncontradoException("Van não encontrada.");
                veiculoParaVenda = vans.remove(vanIndex);
                break;
            default:
                throw new InputMismatchException("Opção de veículo inválida.");
        }

        System.out.print("Informe o valor final da venda: R$");
        double valor = scanner.nextDouble();
        scanner.nextLine();

        if (veiculoParaVenda != null) {
            Venda novaVenda = new Venda(veiculoParaVenda, comprador, valor);
            vendas.add(novaVenda);
            System.out.println("Venda executada com sucesso!");
            novaVenda.exibirDetalhesVenda();
        } else {
            System.out.println("Erro: Veículo não selecionado.");
        }
    }
    
    private static void cadastrarCliente(Scanner scanner) {
        try {
            System.out.println("### Cadastro de Cliente ###");
            System.out.print("Digite o nome do cliente: ");
            String nome = scanner.nextLine();
            System.out.print("Digite a idade do cliente: ");
            int idade = scanner.nextInt();
            scanner.nextLine();
            System.out.print("Digite o endereço do cliente: ");
            String endereco = scanner.nextLine();
            System.out.print("Digite o telefone para contato: ");
            String telefone = scanner.nextLine();
            System.out.print("Digite o email do cliente: ");
            String email = scanner.nextLine();
            System.out.print("Digite a altura do cliente (em CM): ");
            double altura = scanner.nextDouble();
            scanner.nextLine();
            System.out.print("Digite o peso do cliente (em KG): ");
            double peso = scanner.nextDouble();
            scanner.nextLine();
            System.out.print("Digite a quantidade de familiares do cliente (incluindo ele mesmo): ");
            int quantidadeFamiliares = scanner.nextInt();
            scanner.nextLine();

            Pessoa novoCliente = new Pessoa(nome, idade, endereco, telefone, email, altura, peso, quantidadeFamiliares);
            clientes.add(novoCliente);

            System.out.println("O cliente " + nome + " foi cadastrado com sucesso!");
        } catch (InputMismatchException e) {
            System.out.println("Erro: Entrada inválida. Certifique-se de inserir os dados corretamente!");
            scanner.nextLine();
        }
    }
    
    private static void gerarRelatorio() {
        if (vendas.isEmpty()) {
            System.out.println("Não existem vendas cadastradas!");
            return;
        }
        System.out.println("### Relatório de Vendas ###");
        double lucroTotal = 0;
        double prejuizoTotal = 0;

        for (Venda venda : vendas) {
            System.out.println("--- Venda de " + venda.getDataVenda().toLocalDate() + " ---");
            venda.exibirDetalhesVenda();
            double margem = venda.getMargem();
            if (margem >= 0) {
                lucroTotal += margem;
            } else {
                prejuizoTotal += margem;
            }
            System.out.println("----------------------------------------------------------------");
        }

        System.out.println("### Resumo Financeiro ###");
        System.out.println("Lucro Total: R$" + String.format("%.2f", lucroTotal));
        System.out.println("Prejuízo Total: R$" + String.format("%.2f", prejuizoTotal));
        System.out.println("Resultado Final: R$" + String.format("%.2f", (lucroTotal + prejuizoTotal)));
    }
}