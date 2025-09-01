public class Moto extends Veiculo {
    private int cilindradas;
    private boolean partidaEletrica;
    private String categoria;
    private int quantidadeAssentos;

    public Moto(String marca, String modelo, int ano, String cor, double preco, double custoProducao,
                int cilindradas, boolean partidaEletrica, String categoria, int quantidadeAssentos) {

        super(marca, modelo, ano, cor, preco, custoProducao);
        this.cilindradas = cilindradas;
        this.partidaEletrica = partidaEletrica;
        this.categoria = categoria; 
        this.quantidadeAssentos = quantidadeAssentos; 
    }
    
    public int getCilindradas() {
        return cilindradas;
    }
    public boolean isPartidaEletrica(){
        return partidaEletrica;
    }
    public String getCategoria() {
        return categoria;
    }
    public int getQuantidadeAssentos() {
        return quantidadeAssentos;
    }

    public void setCilindradas(int cilindradas) {
        this.cilindradas = cilindradas;
    }
    public void setPartidaEletrica(boolean partidaEletrica) {
        this.partidaEletrica = partidaEletrica;
    }
    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }
    public void setQuantidadeAssentos(int quantidadeAssentos) {
        this.quantidadeAssentos = quantidadeAssentos;
    }

    @Override
    public void exibirInformacoes() {
        super.exibirInformacoes();
        System.out.println("Cilindradas: " + cilindradas);
        System.out.println("Partida elétrica: " + (partidaEletrica ? "Sim" : "Não"));
        System.out.println("Categoria: " + categoria);
        System.out.println("Quantidade de assentos: " + quantidadeAssentos);
    }

    public void empinar() {
        System.out.println("Moto " + getModelo() + " empinando!");
    }
}
