public class Carro extends Veiculo {
    private int nPortas;
    private String tipoCombustivel;
    private int capacidadePortaMalas;
    private String tipoVeiculo; // Sedan, Hatch, SUV, etc.
    private int quantidadeAssentos; // número de lugares

    public Carro(String marca, String modelo, int ano, String cor, double preco,
                 int nPortas, String tipoCombustivel, int capacidadePortaMalas,
                 String tipoVeiculo, int quantidadeAssentos, double custoProducao) {
        super(marca, modelo, ano, cor, preco, custoProducao);
        this.nPortas = nPortas;
        this.tipoCombustivel = tipoCombustivel;
        this.capacidadePortaMalas = capacidadePortaMalas;
        this.tipoVeiculo = tipoVeiculo;
        this.quantidadeAssentos = quantidadeAssentos;
    }

    // Novos getters e setters para o novo atributo.
    public int getnPortas() {
        return nPortas;
    }

    public void setnPortas(int nPortas) {
        this.nPortas = nPortas;
    }

    public String getTipoCombustivel() {
        return tipoCombustivel;
    }

    public void setTipoCombustivel(String tipoCombustivel) {
        this.tipoCombustivel = tipoCombustivel;
    }

    public int getCapacidadePortaMalas() {
        return capacidadePortaMalas;
    }

    public void setCapacidadePortaMalas(int capacidadePortaMalas) {
        this.capacidadePortaMalas = capacidadePortaMalas;
    }

    public String getTipoVeiculo() {
        return tipoVeiculo;
    }

    public void setTipoVeiculo(String tipoVeiculo) {
        this.tipoVeiculo = tipoVeiculo;
    }

    public int getQuantidadeAssentos() {
        return quantidadeAssentos;
    }

    public void setQuantidadeAssentos(int quantidadeAssentos) {
        this.quantidadeAssentos = quantidadeAssentos;
    }

    @Override
    public void exibirInformacoes() {
        super.exibirInformacoes();
        System.out.println("Número de portas: " + nPortas);
        System.out.println("Tipo de combustível: " + tipoCombustivel);
        System.out.println("Capacidade do porta-malas: " + capacidadePortaMalas + " litros");
        System.out.println("Tipo de veículo: " + tipoVeiculo);
        System.out.println("Quantidade de assentos: " + quantidadeAssentos);
    }
}