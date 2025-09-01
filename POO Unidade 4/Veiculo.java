// Adicionado o método `alterarPreco`.
public class Veiculo implements InterfaceVeiculo{
    private String marca;
    private String modelo;
    private int ano;
    private String cor;
    private double preco;
    private int velocidade;
    private double custoProducao; // NOVO: Atributo para custo.

    public Veiculo(String marca, String modelo, int ano, String cor, double preco, double custoProducao) {
        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano;
        this.cor = cor;
        this.preco = preco;
        this.velocidade = 0;
        this.custoProducao = custoProducao; // NOVO: Inicialização do custo.
    }

    public String getMarca() {
        return marca;
    }
    public String getModelo() {
        return modelo;
    }
    public int getAno() {
        return ano;
    }
    public String getCor() {
        return cor;
    }
    public double getPreco() {
        return preco;
    }
    public int getVelocidade() {
        return velocidade;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }
    public void setModelo(String modelo) {
        this.modelo = modelo;
    }
    public void setAno(int ano) {
        this.ano = ano;
    }
    public void setCor(String cor) {
        this.cor = cor;
    }
    public void setPreco(double preco) {
        this.preco = preco;
    }

    public double getCustoProducao() {
        return custoProducao;
    }

    public void setCustoProducao(double custoProducao) {
        this.custoProducao = custoProducao;
    }

    // NOVO: Método para alterar o preço do veículo.
    public void alterarPreco(double novoPreco) {
        if (novoPreco > 0) {
            this.preco = novoPreco;
            System.out.println("Preço atualizado com sucesso! Novo valor: R$ " + novoPreco);
        } else {
            // Uso de exceção personalizada para garantir que o preço seja válido.
            throw new IllegalArgumentException("Erro: O preço deve ser maior que zero.");
        }
    }
    
    @Override
    public void ligar() {
        System.out.println("Veiculo ligado...");
    }

    @Override
    public void desligar() {
        System.out.println("Veiculo desligado...");
    }

    //limitar velocidade max
    @Override
    public void acelerar(int velocidade) {
        this.velocidade += velocidade;
        System.out.println("Veiculo acelerando...");
        System.out.println("Velocidade atual do veiculo: "+this.velocidade+" Km/h");
    }

    //minimo 0 km/h
    @Override
    public void frear(int velocidade) {
        this.velocidade -= velocidade;
        if (this.velocidade < 0) {
            this.velocidade = 0;
        }
        System.out.println("Veiculo desacelerando...");
        System.out.println("Velocidade atual do veiculo: "+this.velocidade+" Km/h");
    }

    @Override
    public void exibirInformacoes() {
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Ano: " + ano);
        System.out.println("Cor: " + cor);
        System.out.println("Preço: R$" + String.format("%.2f", preco)); // Formatação para 2 casas decimais.
    }
    
}