import java.io.*;
import java.util.Scanner;

public class SistemaCadastro {
    
    private static final String ARQUIVO_DB = "alunos.txt";

    // Método para gravar os dados separando por vírgula
    public static void cadastrarAluno(Scanner scan) {
        System.out.print("Nome do aluno: ");
        String nome = scan.nextLine();
        System.out.print("Curso: ");
        String curso = scan.nextLine();
        System.out.print("Nota: ");
        String nota = scan.nextLine();
        
        // Passando "true" no FileOutputStream para ele dar append ao invés de sobrescrever
        try (PrintStream ps = new PrintStream(new FileOutputStream(ARQUIVO_DB, true))) {
            ps.println(nome + "," + curso + "," + nota);
            System.out.println(">> Aluno salvo na base de dados!");
        } catch (IOException e) {
            System.out.println(">> Falha na gravação do registro: " + e.getMessage());
        }
    }

    // Método para ler o arquivo e calcular a média
    public static void listarECalcularMedia() {
        File db = new File(ARQUIVO_DB);
        
        if (!db.exists() || db.length() == 0) {
            System.out.println(">> O banco de dados não existe ou está vazio. Cadastre alguém primeiro.");
            return;
        }

        try (BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(db)))) {
            String linha;
            double somaNotas = 0;
            int qtdAlunos = 0;
            
            System.out.println("\n--- Registros de Alunos ---");
            while ((linha = br.readLine()) != null) {
                String[] dados = linha.split(",");
                if (dados.length == 3) {
                    System.out.println("Nome: " + dados[0] + " | Curso: " + dados[1] + " | Nota: " + dados[2]);
                    somaNotas += Double.parseDouble(dados[2]);
                    qtdAlunos++;
                }
            }
            
            if (qtdAlunos > 0) {
                System.out.printf("\n>> Média geral da base: %.2f\n", (somaNotas / qtdAlunos));
            }
            
        } catch (IOException e) {
            System.out.println(">> Erro de leitura do arquivo.");
        } catch (NumberFormatException e) {
            System.out.println(">> Erro: Uma das notas salvas não é um número válido.");
        }
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int opcao;
        
        do {
            System.out.println("\n--- Sistema de Gestão de Alunos (Modo Texto) ---");
            System.out.println("1 - Novo Cadastro");
            System.out.println("2 - Listar Base e Ver Média Geral");
            System.out.println("0 - Sair");
            System.out.print("Opção: ");
            opcao = Integer.parseInt(scan.nextLine());
            
            switch (opcao) {
                case 1:
                    cadastrarAluno(scan);
                    break;
                case 2:
                    listarECalcularMedia();
                    break;
            }
        } while (opcao != 0);
        
        scan.close();
    }
}

/* 7. Desafio Integrador — Cadastro com Persistência em Arquivo

Desenvolva um sistema de cadastro de alunos que armazene os dados em alunos.txt. Cada
registro deve conter nome, curso e nota. Utilize Scanner para entrada e PrintStream para gravação.

O sistema deve permitir:

• Cadastrar alunos e gravar seus dados.

• Listar os registros utilizando FileInputStream, InputStreamReader e BufferedReader.

• Calcular e exibir a média das notas.

• Informar quando o arquivo não existir ou estiver vazio.

Organize o código em métodos para cadastro, leitura e cálculo da média. Trate exceções de entrada
e saída e feche corretamente os fluxos. */