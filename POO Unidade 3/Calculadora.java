public class Calculadora {
    public static double dividir(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Erro: divisão por zero não permitida!");
        }
        return a / b;
    }

    public static void main(String[] args) {
        System.out.println(dividir(10, 2)); 
        System.out.println(dividir(10, 0)); 
    }
}
