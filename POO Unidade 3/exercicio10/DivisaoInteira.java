package exercicio10;

class DivisaoInteira {
    public int dividir(int a, int b) throws DivisaoInteiraInvalidaException {
        if (b == 0) throw new ArithmeticException("Divisão por zero!");
        if (a % b != 0) throw new DivisaoInteiraInvalidaException("A divisão não é exata!");
        return a / b;
    }
}