public class ConversorTemperatura {
    public static double converterCelsiusParaFahrenheit(double temperaturaCelsius) {
        if (temperaturaCelsius < -273.15) {
            throw new IllegalArgumentException("Erro: temperatura abaixo do zero absoluto!");
        }
        return (temperaturaCelsius * 9/5) + 32;
    }

    public static void main(String[] args) {
        try {
            System.out.println(converterCelsiusParaFahrenheit(-280));
        } catch (IllegalArgumentException e) {
            System.out.println("Erro." + e.getMessage());
        }
    }
}
