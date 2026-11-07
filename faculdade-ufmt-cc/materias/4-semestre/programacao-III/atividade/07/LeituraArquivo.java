import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.Scanner;

public class LeituraArquivo {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Manda o caminho do arquivo de texto: ");
        String caminho = scan.nextLine();
        
        // O try-with-resources já fecha os fluxos automaticamente no final, poupando código no finally
        try (BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(caminho)))) {
            String linha;
            System.out.println("\n--- Conteúdo do Arquivo ---");
            while ((linha = br.readLine()) != null) {
                System.out.println(linha);
            }
        } catch (IOException e) {
            System.out.println("Erro: Não consegui abrir o arquivo. Verifica se o caminho tá certo ou se tens permissão de leitura.");
        } finally {
            scan.close();
        }
    }
}

/* 1. Leitura de Arquivo de Texto

Solicite ao usuário o caminho de um arquivo de texto. Utilize FileInputStream, InputStreamReader
e BufferedReader para abrir o arquivo, ler seu conteúdo linha por linha e exibi-lo no console.

Trate possíveis erros com try-catch, considerando IOException. Feche corretamente os fluxos
utilizados e apresente uma mensagem caso o arquivo não possa ser aberto. */