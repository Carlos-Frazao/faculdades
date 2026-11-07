import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class OrganizadorArquivos {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Informa o caminho de um diretório alvo: ");
        String caminho = scan.nextLine();
        File dir = new File(caminho);
        int opcao;
        
        do {
            System.out.println("\n--- Gerenciador ---");
            System.out.println("1 - Verificar se existe");
            System.out.println("2 - Criar diretório");
            System.out.println("3 - Listar arquivos e tamanho");
            System.out.println("4 - Criar novo arquivo txt aqui dentro");
            System.out.println("0 - Sair");
            System.out.print("> ");
            opcao = Integer.parseInt(scan.nextLine());
            
            switch (opcao) {
                case 1:
                    System.out.println(dir.exists() ? ">> O diretório existe." : ">> Não existe.");
                    break;
                case 2:
                    if (!dir.exists()) {
                        System.out.println(dir.mkdirs() ? ">> Diretório criado!" : ">> Falha ao criar.");
                    } else {
                        System.out.println(">> Já existe.");
                    }
                    break;
                case 3:
                    if (dir.exists() && dir.isDirectory()) {
                        File[] arquivos = dir.listFiles();
                        if (arquivos != null) {
                            for (File f : arquivos) {
                                System.out.println(f.getAbsolutePath() + " | Tamanho: " + f.length() + " bytes");
                            }
                        }
                    } else {
                        System.out.println(">> Caminho inválido ou não é um diretório.");
                    }
                    break;
                case 4:
                    if (dir.exists() && dir.isDirectory()) {
                        System.out.print("Nome do novo arquivo (ex: teste.txt): ");
                        String nomeArq = scan.nextLine();
                        File novoArq = new File(dir, nomeArq);
                        try {
                            System.out.println(novoArq.createNewFile() ? ">> Arquivo criado." : ">> Arquivo já existe.");
                        } catch (IOException e) {
                            System.out.println(">> Erro de I/O ao criar arquivo.");
                        }
                    } else {
                        System.out.println(">> Diretório alvo inválido.");
                    }
                    break;
            }
        } while (opcao != 0);
        
        scan.close();
    }
}

/* 6. Organização de Arquivos com a Classe File

Solicite o caminho de um diretório e desenvolva um menu utilizando a classe File.

• Verificar se o diretório existe.

• Criar o diretório, caso ainda não exista.

• Listar arquivos e subdiretórios.

• Exibir caminho absoluto e tamanho dos arquivos.

• Criar um novo arquivo de texto dentro do diretório.

Verifique se o caminho informado corresponde a um diretório válido antes de executar as operações
e apresente mensagens para operações não concluídas. */