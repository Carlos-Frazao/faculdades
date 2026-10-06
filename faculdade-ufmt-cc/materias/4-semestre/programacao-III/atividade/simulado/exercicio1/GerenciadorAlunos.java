package exercicio1;

import java.util.ArrayList;
import java.util.Iterator;

public class GerenciadorAlunos {
    // Atributo estático que conta quantos alunos foram registrados
    public static int totalAlunos = 0;

    // Coleção ArrayList<String> para armazenar os nomes dos alunos
    private ArrayList<String> nomesAlunos;

    public GerenciadorAlunos() {
        this.nomesAlunos = new ArrayList<>();
    }

    // Método auxiliar para registrar alunos e incrementar o contador estático
    public void adicionarAluno(String nome) {
        nomesAlunos.add(nome);
        totalAlunos++;
    }

    // Método removerAluno utilizando obrigatoriamente a interface Iterator
    public void removerAluno(String nome) {
        Iterator<String> iterator = nomesAlunos.iterator();
        while (iterator.hasNext()) {
            String alunoAtual = iterator.next();
            if (alunoAtual.equals(nome)) {
                iterator.remove();
                totalAlunos--;
                System.out.println("Aluno removido: " + nome);
                return;
            }
        }
        System.out.println("Aluno não encontrado: " + nome);
    }

    // Método estático exibirTotal()
    public static void exibirTotal() {
        System.out.println("Total de alunos registrados: " + totalAlunos);
    }

    // Método main para testar a implementação
    public static void main(String[] args) {
        GerenciadorAlunos gerenciador = new GerenciadorAlunos();
        gerenciador.adicionarAluno("Carlos");
        gerenciador.adicionarAluno("Ana");
        gerenciador.adicionarAluno("Marcos");

        GerenciadorAlunos.exibirTotal();

        gerenciador.removerAluno("Ana");
        GerenciadorAlunos.exibirTotal();
    }
}