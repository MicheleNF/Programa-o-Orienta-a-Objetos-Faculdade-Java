import java.util.Scanner;

public class Circulo {
    double raio;

    public Circulo(double raio) {
        this.raio = raio;
    }

    public double calcularArea() {
        return Math.PI * raio * raio;
    }

    public double calcularPerimetro() {
        return 2 * Math.PI * raio;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o raio do círculo: ");
        double r = sc.nextDouble();

        Circulo c = new Circulo(r);

        System.out.println("Raio informado: " + r);
        System.out.println("Área do círculo calculado: " + c.calcularArea());
        System.out.println("Perímetro do círculo calculado: " + c.calcularPerimetro());

        sc.close();
    }
}
