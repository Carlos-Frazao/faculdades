import java.util.Scanner;

public class ValidacaoRaiz {
    
    // O 'throws' avisa: "Cuidado, este método pode lançar essa exceção"
    public static double calcularRaiz(int numero) throws IllegalArgumentException {
        if (numero < 0) {
            // O 'throw' é o ato de jogar a exceção na cara do sistema
            throw new IllegalArgumentException("Números negativos não possuem raiz quadrada real.");
        }
        return Math.sqrt(numero);
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Digita um número pra calcular a raiz: ");
        int num = scan.nextInt();
        
        try {
            double raiz = calcularRaiz(num);
            System.out.println("A raiz quadrada de " + num + " é: " + raiz);
        } catch (IllegalArgumentException e) {
            // Capturo a exceção que eu mesmo lancei lá no método
            System.out.println("Erro de Validação: " + e.getMessage());
        } finally {
            scan.close();
        }
    }
}

/* 3. Validação de Raiz Quadrada

Implemente um método calcularRaiz(int numero) que retorne a raiz quadrada do número. Se o valor
for negativo, lance uma IllegalArgumentException com mensagem explicativa. Declare na assinatura
do método as exceções que forem necessárias e capture a exceção no main. Teste zero, número
positivo e número negativo.

Requisitos:

• O código deve compilar e executar em Java.

• Apresente mensagens claras para o usuário.

• Teste pelo menos um caso válido e um caso inválido. */