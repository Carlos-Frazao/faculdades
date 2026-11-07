import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class RegistroDeNotas {
    public static void main(String[] args) {
        Map<String, List<Double>> diario = new HashMap<>();
        Scanner scan = new Scanner(System.in);
        int opcao;
        
        do {
            System.out.println("\n--- Diário Avançado ---");
            System.out.println("1 - Injetar nota pra um aluno");
            System.out.println("2 - Ver média de um aluno");
            System.out.println("3 - Listar médias de todos");
            System.out.println("4 - Remover aluno");
            System.out.println("0 - Sair do script");
            System.out.print(">> ");
            opcao = Integer.parseInt(scan.nextLine());
            
            switch (opcao) {
                case 1:
                    System.out.print("Nome: ");
                    String nome = scan.nextLine();
                    // Se a chave for nova, cria a lista vazia pra ela
                    diario.putIfAbsent(nome, new ArrayList<>());
                    
                    System.out.print("Qual a nota? ");
                    double nota = Double.parseDouble(scan.nextLine());
                    diario.get(nome).add(nota);
                    System.out.println(">> Lançado no sistema.");
                    break;
                    
                case 2:
                    System.out.print("Aluno: ");
                    String busca = scan.nextLine();
                    if (diario.containsKey(busca)) {
                        List<Double> notas = diario.get(busca);
                        double soma = 0;
                        for (double n : notas) soma += n;
                        double media = (notas.size() > 0) ? (soma / notas.size()) : 0;
                        System.out.printf(">> Média do %s: %.2f\n", busca, media);
                    } else {
                        System.out.println(">> Aluno offline do sistema.");
                    }
                    break;
                    
                case 3:
                    System.out.println("\nMédias Gerais da Turma:");
                    // Rodando aquele foreach maroto direto no iterador do HashMap
                    for (Map.Entry<String, List<Double>> entry : diario.entrySet()) {
                        double somaTurma = 0;
                        for (double n : entry.getValue()) somaTurma += n;
                        double mediaTurma = (entry.getValue().size() > 0) ? (somaTurma / entry.getValue().size()) : 0;
                        System.out.printf("- %s: %.2f\n", entry.getKey(), mediaTurma);
                    }
                    break;
                    
                case 4:
                    System.out.print("Qual aluno expulsar? ");
                    String rem = scan.nextLine();
                    if (diario.remove(rem) != null) System.out.println(">> Registro deletado.");
                    else System.out.println(">> Aluno nem existia.");
                    break;
            }
        } while (opcao != 0);
        
        scan.close();
    }
}

/* 7. Desafio Integrador — Registro de Notas

Crie um programa para registrar as notas de alunos utilizando Map<String, List<Double>>. A chave
deve ser o nome do aluno e o valor, uma lista com suas notas.

O programa deve:

• Cadastrar alunos e suas notas, permitindo mais de uma nota por aluno.

• Calcular e exibir a média de cada aluno.

• Listar os alunos cadastrados e suas médias.

• Permitir consultar um aluno pelo nome e informar quando ele não existir.

• Remover um aluno e exibir os dados atualizados.

Utilize generics e as interfaces List e Map com implementações concretas adequadas, como

ArrayList e HashMap. */