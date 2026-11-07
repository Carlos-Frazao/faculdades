import java.util.HashSet;
import java.util.Scanner;

public class PalavrasUnicas {
    public static void main(String[] args) {
        HashSet<String> palavras = new HashSet<>();
        Scanner scan = new Scanner(System.in);
        
        System.out.println("Vai digitando palavras aí. Digita 'fim' pra parar o script.");
        
        while (true) {
            System.out.print("> ");
            String input = scan.nextLine();
            
            if (input.equalsIgnoreCase("fim")) {
                break; // Gatilho pra quebrar o loop
            }
            
            palavras.add(input);
        }
        
        System.out.println("\nPalavras únicas cadastradas: " + palavras);
        
        if (palavras.contains("Java")) {
            System.out.println("A palavra 'Java' foi inserida. Sucesso!");
        } else {
            System.out.println("Não achei a palavra 'Java'.");
        }
        
        System.out.println("Quantidade total de palavras distintas: " + palavras.size());
        scan.close();
    }
}

/* 2. Palavras Únicas

Crie um programa que leia palavras do teclado até que o usuário digite "fim". Armazene as palavras
em um HashSet<String>.

Ao final, o programa deve:

• Exibir as palavras únicas, sem repetições.

• Informar se a palavra "Java" foi digitada.

• Mostrar a quantidade de palavras distintas armazenadas.

Utilize add(), contains() e um laço para percorrer o conjunto. */