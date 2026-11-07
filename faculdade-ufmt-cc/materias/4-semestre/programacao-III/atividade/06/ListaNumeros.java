import java.util.ArrayList;
import java.util.Scanner;

public class ListaNumeros {
    public static void main(String[] args) {
        ArrayList<Integer> numeros = new ArrayList<>();
        Scanner scan = new Scanner(System.in);
        int soma = 0;
        
        // Laço pegando os 10 inputs
        for (int i = 0; i < 10; i++) {
            System.out.print("Digita o número " + (i + 1) + ": ");
            int num = scan.nextInt();
            numeros.add(num);
            soma += num;
        }
        
        System.out.println("\nNúmeros cadastrados: " + numeros);
        
        double media = (double) soma / numeros.size();
        System.out.println("Soma: " + soma);
        System.out.println("Média: " + media);
        
        // Removendo os pares com função lambda direto no ArrayList
        numeros.removeIf(n -> n % 2 == 0);
        
        System.out.println("Lista atualizada (só ímpares sobram): " + numeros);
        scan.close();
    }
}

/* 1. Lista de Números

Crie um programa em Java que utilize um ArrayList<Integer> para armazenar 10 números inteiros
digitados pelo usuário.

O programa deve:

• Exibir todos os números cadastrados.

• Calcular e apresentar a soma e a média dos valores.

• Remover todos os números pares e exibir a lista atualizada.

Utilize métodos como add() e removeIf(), além de um laço de repetição para percorrer a lista. */