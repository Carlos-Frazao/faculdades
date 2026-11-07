import java.util.Scanner;

public class DivisaoSegura {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        
        try {
            System.out.print("Digita o primeiro número (numerador): ");
            int num1 = scan.nextInt();
            
            System.out.print("Digita o segundo número (denominador): ");
            int num2 = scan.nextInt();
            
            int resultado = num1 / num2; // Se num2 for 0, o código pula pro catch na hora
            System.out.println("Resultado da divisão: " + resultado);
            
        } catch (ArithmeticException e) {
            // Peguei o erro!
            System.out.println("Erro: Cara, não dá para dividir por zero na matemática. Tenta outro número.");
        } catch (Exception e) {
            // Um catch genérico só de segurança, vai que digita letra...
            System.out.println("Erro inesperado: Digita apenas números inteiros.");
        } finally {
            scan.close();
        }
    }
}

/* 1. Divisão Segura

Escreva um programa Java que leia dois números inteiros e calcule a divisão do primeiro pelo
segundo. Utilize try-catch para tratar a divisão por zero. Exiba uma mensagem amigável quando o
divisor for zero e, caso contrário, apresente o resultado. Teste com pelo menos três pares de valores.

Requisitos:

• O código deve compilar e executar em Java.

• Apresente mensagens claras para o usuário.

• Teste pelo menos um caso válido e um caso inválido. */