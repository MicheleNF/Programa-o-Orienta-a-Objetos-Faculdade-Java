import java.time.LocalDateTime;

public class Venda {
    private Veiculo veiculo;
    private Pessoa comprador;
    private double valorVenda; 
    private double margem;
    private LocalDateTime dataVenda;

    public Venda(Veiculo veiculo, Pessoa comprador, double valorVenda){
        this.veiculo = veiculo;
        this.comprador = comprador;
        this.valorVenda = valorVenda;
        this.dataVenda = LocalDateTime.now();
        // CÁLCULO DE LUCRO/PREJUÍZO
        this.margem = valorVenda - veiculo.getCustoProducao();
    }

    public Veiculo getVeiculo() {
        return veiculo;
    }
    public Pessoa getComprador() {
        return comprador;
    }
    public double getValorVenda() {
        return valorVenda;
    }
    public double getMargem() {
        return margem;
    }
    public LocalDateTime getDataVenda() {
        return dataVenda;
    }
    
    public void setVeiculo(Veiculo veiculo) {
        this.veiculo = veiculo;
    }
    public void setComprador(Pessoa comprador) {
        this.comprador = comprador;
    }
    public void setValorVenda(double valorVenda) {
        this.valorVenda = valorVenda;
    }
    public void setDataVenda(LocalDateTime dataVenda) {
        this.dataVenda = dataVenda;
    }

    public void exibirDetalhesVenda(){
        System.out.println("Detalhes da venda");
        System.out.println("Veiculo: "+veiculo.getModelo()+ " - Ano: "+veiculo.getAno());
        System.out.println("Comprador: "+comprador.getNome()+ " contato: "+comprador.getTelefone());
        System.out.println("Valor da venda: R$"+String.format("%.2f", valorVenda));
        System.out.println("Lucro/Prejuízo: R$"+String.format("%.2f", margem));
        System.out.println("Data da venda: "+ dataVenda);
    }
}