import java.util.Scanner;

public class OperacoesBasicas {
    static Scanner entrada = new Scanner(System.in);
    public static void main(String[] args){
        
        System.out.println("Informe qual operação deseja fazer: ");
        System.out.println(" 1 = + ");
        System.out.println(" 2 = - ");
        System.out.println(" 3 = * ");
        System.out.println(" 4 = / ");
        String op = entrada.nextLine();
        switch (op) {
            case "1": // Soma
                System.out.print("Informe o primeiro número: ");
                int num1 = entrada.nextInt();
                System.out.print("Informe o segundo número: ");
                int num2 = entrada.nextInt();
                int soma = num1 + num2;
                System.out.println("O resultado da soma é: " + soma);
                break;
            case "2": // Subtração 
                System.out.print("Informe o primeiro número: ");
                int num3 = entrada.nextInt();
                System.out.print("Informe o segundo número: ");   
                int num4 = entrada.nextInt();
                int subtracao = num3 - num4;
                System.out.println("O resultado da subtração é: " + subtracao);
                break;
            case "3": // Multiplicação
                System.out.print("Informe o primeiro número: ");
                int num5 = entrada.nextInt();
                System.out.print("Informe o segundo número: ");
                int num6 = entrada.nextInt();
                int multiplicacao = num5 * num6;
                System.out.println("O resultado da multiplicação é: " + multiplicacao);
                break;
            case "4": // Divisão
                System.out.print("Informe o primeiro número: ");
                int num7 = entrada.nextInt();
                System.out.print("Informe o segundo número: ");   
                int num8 = entrada.nextInt();
                double divisao = (double) num7 / num8;
                System.out.println("O resultado da divisão é: " + divisao);
                break; 
        }
    }
}
