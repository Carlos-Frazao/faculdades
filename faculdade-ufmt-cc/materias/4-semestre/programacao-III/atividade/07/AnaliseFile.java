import java.io.File;
import java.util.Scanner;

public class AnaliseFile {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Informa o caminho absoluto (ex: /home/carlos/Documentos): ");
        String caminho = scan.nextLine();
        
        File recurso = new File(caminho);
        
        if (recurso.exists()) {
            System.out.println("Caminho Absoluto: " + recurso.getAbsolutePath());
            
            if (recurso.isFile()) {
                System.out.println("Tipo: Arquivo");
                System.out.println("Tamanho: " + recurso.length() + " bytes");
            } else if (recurso.isDirectory()) {
                System.out.println("Tipo: Diretório");
                System.out.println("\n--- Conteúdo do Diretório ---");
                
                File[] arquivos = recurso.listFiles();
                if (arquivos != null) {
                    for (File f : arquivos) {
                        System.out.println(f.getName() + (f.isDirectory() ? " (Pasta)" : " (Arquivo)"));
                    }
                }
            }
        } else {
            System.out.println(">> Erro: Esse recurso não existe no sistema.");
        }
        
        scan.close();
    }
}

/* 3. Análise de Arquivos e Diretórios

Solicite um caminho e utilize a classe File para verificar se o recurso existe, se é arquivo ou diretório,
seu caminho absoluto e, caso seja arquivo, seu tamanho em bytes.

Como desafio adicional, se for um diretório, liste os arquivos e subdiretórios contidos nele. */