public class Calculadora {

    // Método somar() para dois inteiros
    public int somar(int a, int b) {
        return a + b;
    }

    // Método somar() para dois doubles
    public double somar(double a, double b) {
        return a + b;
    }

    // Método somar() para três inteiros
    public int somar(int a, int b, int c) {
        return a + b + c;
    }

    // Função principal 
    public static void main(String[] atgs) {
        System.out.println("Tesete");

        // Criando o objeto da classe Calculadora
        Calculadora calc = new Calculadora();

        // Fazendo a saída para todos os métodos
        System.out.println("Soma de dois inteiros (5 + 10): " + calc.somar(5, 10));
        System.out.println("Soma de dois doubles (5.5 + 10.2): " + calc.somar(5.5, 10.2));
        System.out.println("Soma de três inteiros (5 + 10 + 15): " + calc.somar(5, 10, 15));
    }
}
/* 5. Crie uma classe Calculadora com métodos somar() sobrecarregados 
para: dois inteiros, dois doubles, três inteiros. No main, teste cada versão 
do método e exiba os resultados. */