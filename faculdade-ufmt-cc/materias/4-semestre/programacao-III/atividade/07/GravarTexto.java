import java.io.PrintStream;
import java.io.IOException;
import java.util.Scanner;

public class GravarTexto {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        
        System.out.println("Vai digitando tuas anotações. Digita 'FIM' para fechar e salvar o arquivo.");
        
        try (PrintStream ps = new PrintStream("anotacoes.txt")) {
            while (true) {
                System.out.print("> ");
                String entrada = scan.nextLine();
                
                if (entrada.equalsIgnoreCase("FIM")) {
                    break; // Sai do laço sem gravar a palavra FIM
                }
                
                ps.println(entrada); // Grava a linha no .txt
            }
            System.out.println(">> Gravação concluída com sucesso no arquivo 'anotacoes.txt'.");
        } catch (IOException e) {
            System.out.println(">> Deu ruim na hora de criar ou gravar no arquivo: " + e.getMessage());
        } finally {
            scan.close();
        }
    }
}

/* 2. Registro de Texto em Arquivo

Leia várias linhas digitadas pelo usuário utilizando Scanner e grave-as em anotacoes.txt com

PrintStream.

O programa deve gravar cada entrada em uma linha diferente e encerrar quando o usuário digitar

FIM, sem gravar essa palavra. Ao final, informe que a gravação foi concluída e verifique se ocorreu
algum problema. */