import java.util.Scanner;

public class DivisaoZero {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Digite um número: ");
            int num = sc.nextInt();
            int resultado = num / 0; 
        } catch (ArithmeticException e) {
            System.out.println( "Não é possível dividir por zero!");
        }
        sc.close();
    }
}