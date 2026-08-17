import java.util.Scanner;

public class Boleano {
    // Criando o objeto scanner para entrada de dados
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args){
        System.out.print("Informe, F ou V: ");
        String var1 = scanner.nextLine();
        System.out.print("Informe, F ou V: ");
        String var2 = scanner.nextLine();
        System.out.print("Informe, F ou V: ");
        String var3 = scanner.nextLine();

        System.out.println("Você digitou: " + var1);
        System.out.println("Você digitou: " + var2);
        System.out.println("Você digitou: " + var3);

        scanner.close();
    }
}