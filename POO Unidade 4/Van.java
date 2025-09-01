public class Van extends Veiculo {
    private int capacidadeCarga;      
    private int quantidadeAssentos;   
    private String tipoVeiculo;      

    public Van(String marca, String modelo, int ano, String cor, double preco, int capacidadeCarga, int quantidadeAssentos, String tipoVeiculo, double custoProducao) {
        super(marca, modelo, ano, cor, preco, custoProducao);
        this.capacidadeCarga = capacidadeCarga;
        this.quantidadeAssentos = quantidadeAssentos;
        this.tipoVeiculo = tipoVeiculo;
    }

    public int getCapacidadeCarga() {
        return capacidadeCarga;
    }
    
    public void setCapacidadeCarga(int capacidadeCarga) {
        this.capacidadeCarga = capacidadeCarga;
    }

    public int getQuantidadeAssentos() {
        return quantidadeAssentos;
    }

    public void setQuantidadeAssentos(int quantidadeAssentos) {
        this.quantidadeAssentos = quantidadeAssentos;
    }

    public String getTipoVeiculo() {
        return tipoVeiculo;
    }

    public void setTipoVeiculo(String tipoVeiculo) {
        this.tipoVeiculo = tipoVeiculo;
    }

    @Override
    public void exibirInformacoes() {
        super.exibirInformacoes();
        System.out.println("Capacidade de carga: " + capacidadeCarga + " kg");
        System.out.println("Quantidade de assentos: " + quantidadeAssentos);
        System.out.println("Tipo de veículo: " + tipoVeiculo);
    }
}