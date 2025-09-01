package exercicio9;

public class Carro {
    private String marca;
    private String modelo;
    private int ano;
    private boolean ligado;
    private int velocidade;

    public Carro(String marca, String modelo, int ano) {
        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano;
        this.ligado = false;
        this.velocidade = 0;
    }

    public void ligar() {
        if (!ligado) {
            ligado = true;
            System.out.println("O carro " + getInfo() + " foi ligado.");
        } else {
            System.out.println("O carro " + getInfo() + " já está ligado.");
        }
    }

    public void desligar() {
        if (ligado) {
            ligado = false;
            velocidade = 0;
            System.out.println("O carro " + getInfo() + " foi desligado.");
        } else {
            System.out.println("O carro " + getInfo() + " já está desligado.");
        }
    }

    public void acelerar() {
        if (ligado) {
            velocidade += 10;
            System.out.println("O carro " + getInfo() + " acelerou. Velocidade atual: " + velocidade + " km/h");
        } else {
            System.out.println("Não é possível acelerar. O carro " + getInfo() + " está desligado.");
        }
    }

    public String getInfo() {
        return marca + " " + modelo + " (" + ano + ")";
    }
}