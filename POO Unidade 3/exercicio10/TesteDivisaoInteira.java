package exercicio10;

public class TesteDivisaoInteira {
    public static void main(String[] args) {
        DivisaoInteira d = new DivisaoInteira();
        try {
            System.out.println(d.dividir(10, 3));
        } catch (Exception e) {
            System.out.println("Erro. " + e.getMessage());
        }
    }
}
