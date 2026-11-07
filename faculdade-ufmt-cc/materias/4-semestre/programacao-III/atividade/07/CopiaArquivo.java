import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;

public class CopiaArquivo {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        
        System.out.print("Caminho do arquivo de origem: ");
        String origem = scan.nextLine();
        
        System.out.print("Caminho do destino (com o nome do novo arquivo): ");
        String destino = scan.nextLine();
        
        try (FileInputStream fis = new FileInputStream(origem);
             FileOutputStream fos = new FileOutputStream(destino)) {
             
            byte[] buffer = new byte[1024]; // Lendo de 1KB em 1KB para ser mais rápido
            int bytesLidos;
            
            System.out.println("Copiando...");
            while ((bytesLidos = fis.read(buffer)) > 0) {
                fos.write(buffer, 0, bytesLidos); // Escreve exatamente a quantidade de bytes lida
            }
            
            System.out.println(">> Operação concluída. Arquivo copiado sem alterar os bytes.");
            
        } catch (IOException e) {
            System.out.println(">> Erro na operação: Falha de leitura/escrita ou arquivo inexistente.");
        } finally {
            scan.close();
        }
    }
}

/* 4. Cópia de Arquivo

Implemente um programa que copie um arquivo para outro destino utilizando FileInputStream para
leitura e FileOutputStream para escrita.

Solicite os caminhos de origem e destino. Copie o conteúdo sem alterar os bytes, informe quando a
operação terminar e trate erros como arquivo de origem inexistente ou falhas de leitura e escrita.
Teste com um arquivo de texto e, se possível, uma imagem. */