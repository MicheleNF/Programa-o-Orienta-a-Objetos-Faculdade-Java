import java.util.Scanner;

public class Retangulo {
    double comprimento;
    double largura;

    public Retangulo(double comprimento, double largura) {
        this.comprimento = comprimento;
        this.largura = largura;
    }

    public double calcularArea() {
        return comprimento * largura;
    }

    public double calcularPerimetro() {
        return 2 * (comprimento + largura);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o comprimento do retângulo: ");
        double comprimento = sc.nextDouble();

        System.out.print("Digite a largura do retângulo: ");
        double largura = sc.nextDouble();

        Retangulo r = new Retangulo(comprimento, largura);

        System.out.println("\n******* RESULTADO ******");
        System.out.println("Comprimento: " + comprimento);
        System.out.println("Largura: " + largura);
        System.out.println("Área do retângulo: " + r.calcularArea());
        System.out.println("Perímetro do retângulo: " + r.calcularPerimetro());

        sc.close();
    }
}
