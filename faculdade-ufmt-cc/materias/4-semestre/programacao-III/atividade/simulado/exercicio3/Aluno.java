package exercicio3;

public class Aluno extends Pessoa {
    private String matricula;

    public Aluno(String nome, int idade, String matricula) {
        super(nome, idade); // Inicializa os atributos herdados da superclasse
        this.matricula = matricula;
    }

    public void exibirDados() {
        System.out.println("Aluno: " + nome + " | Idade: " + idade + " | Matrícula: " + matricula);
    }
}