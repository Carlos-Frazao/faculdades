package exercicio5;

public class CalculadoraRaiz {

    // Método estático com throws na assinatura e lançamento explícito com throw
    public static double calcularRaiz(int numero) throws IllegalArgumentException {
        if (numero < 0) {
            throw new IllegalArgumentException("Erro: Não é possível calcular a raiz quadrada de um número negativo (" + numero + ").");
        }
        return Math.sqrt(numero);
    }

    // Método main invocando com valor negativo dentro de try-catch-finally
    public static void main(String[] args) {
        int valorTeste = -16;

        try {
            System.out.println("Tentando calcular a raiz de " + valorTeste + "...");
            double resultado = calcularRaiz(valorTeste);
            System.out.println("Resultado: " + resultado);
        } catch (IllegalArgumentException e) {
            System.out.println("Exceção capturada no catch -> " + e.getMessage());
        } finally {
            System.out.println("Bloco finally executado: Operação de cálculo finalizada.");
        }
    }
}