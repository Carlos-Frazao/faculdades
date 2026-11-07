import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class AnaliseTexto {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Caminho do arquivo de texto: ");
        String caminho = scan.nextLine();
        
        int linhas = 0, palavras = 0, caracteres = 0;
        String maiorLinha = "";
        
        try (BufferedReader br = new BufferedReader(new FileReader(caminho))) {
            String linha;
            
            while ((linha = br.readLine()) != null) {
                linhas++;
                caracteres += linha.length();
                
                // Se a linha não for vazia, divide pelos espaços para contar as palavras
                if (!linha.trim().isEmpty()) {
                    palavras += linha.trim().split("\\s+").length;
                }
                
                if (linha.length() > maiorLinha.length()) {
                    maiorLinha = linha;
                }
            }
            
            System.out.println("\n--- Relatório ---");
            System.out.println("Linhas: " + linhas);
            System.out.println("Palavras: " + palavras);
            System.out.println("Caracteres: " + caracteres);
            System.out.println("Maior linha (" + maiorLinha.length() + " caracteres): " + maiorLinha);
            
        } catch (IOException e) {
            System.out.println(">> Erro ao ler o arquivo.");
        } finally {
            scan.close();
        }
    }
}

/* 5. Contagem de Linhas, Palavras e Caracteres

Receba o caminho de um arquivo de texto e percorra seu conteúdo com BufferedReader.

Apresente a quantidade de linhas, palavras e caracteres, além da linha com o maior número de
caracteres. Continue a leitura até que readLine() retorne null e trate possíveis exceções. */