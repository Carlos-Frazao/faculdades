import java.util.Scanner;

public class DesafioCadastro {

    // Método para validar idade propagando erro
    public static void validarIdade(int idade) throws IllegalArgumentException {
        if (idade < 0) {
            throw new IllegalArgumentException("Idade não pode ser negativa.");
        }
    }

    // Método para validar nota propagando erro
    public static void validarNota(double nota) throws IllegalArgumentException {
        if (nota < 0 || nota > 10) {
            throw new IllegalArgumentException("Nota deve ser entre 0 e 10.");
        }
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int aceitos = 0;
        int rejeitados = 0;
        
        System.out.println("=== Sistema de Cadastro de Alunos ===");
        System.out.println("Digite 'sair' no nome para encerrar.\n");

        while (true) {
            try {
                System.out.print("Nome do aluno: ");
                String nome = scan.nextLine();
                
                if (nome.equalsIgnoreCase("sair")) {
                    break;
                }
                
                System.out.print("Idade: ");
                int idade = Integer.parseInt(scan.nextLine()); // Risco de NumberFormatException
                validarIdade(idade); // Risco de IllegalArgumentException
                
                System.out.print("Nota: ");
                double nota = Double.parseDouble(scan.nextLine());
                validarNota(nota);
                
                System.out.println(">>> Cadastro de " + nome + " aceito com sucesso!\n");
                aceitos++;
                
            } catch (NumberFormatException e) {
                System.out.println(">>> Cadastro rejeitado: Digite apenas números válidos para idade e nota.\n");
                rejeitados++;
            } catch (IllegalArgumentException e) {
                System.out.println(">>> Cadastro rejeitado: " + e.getMessage() + "\n");
                rejeitados++;
            } catch (Exception e) {
                System.out.println(">>> Cadastro rejeitado por erro inesperado.\n");
                rejeitados++;
            }
        }
        
        System.out.println("\n=== Resumo do Expediente ===");
        System.out.println("Cadastros Aceitos: " + aceitos);
        System.out.println("Cadastros Rejeitados: " + rejeitados);
        
        scan.close();
    }
}

/* 7. Desafio Integrador – Cadastro de Alunos

Desenvolva um programa Java para cadastrar vários alunos. Para cada aluno, solicite nome, idade e
nota. Trate entradas inválidas para idade e nota, incluindo texto onde se espera um número. A idade
não pode ser negativa e a nota deve estar entre 0 e 10; para valores fora dessas faixas, lance uma
exceção apropriada. Organize a validação em métodos separados e utilize throw, throws, try-catch e

finally de forma coerente. O programa deve informar se cada cadastro foi aceito ou rejeitado e
continuar permitindo novos cadastros após um erro. Ao final, apresente quantos cadastros foram
aceitos e rejeitados. Teste entradas válidas e inválidas.

Requisitos:

• O código deve compilar e executar em Java.

• Apresente mensagens claras para o usuário.

• Teste pelo menos um caso válido e um caso inválido. */