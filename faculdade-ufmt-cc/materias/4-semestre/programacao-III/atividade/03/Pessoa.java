// 1. Classe base (Pai)
public class Pessoa {
    String nome;
    int idade;

    // Construtor da classe Pessoa
    public Pessoa(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
    }

    // Função principal
    public static void main(String[] args) {
        // 4. Instanciando um objeto de Aluno
        Aluno aluno = new Aluno("João Silva", 20, "2023001");

        // Mostrando as informações
        System.out.println("Nome: " + aluno.nome);
        System.out.println("Idade: " + aluno.idade);
        System.out.println("Matrícula: " + aluno.matricula);
    }
}

// 2. Classe derivada (Filha)
class Aluno extends Pessoa {
    String matricula;

    // 3. Construtor de Aluno usando super()
    public Aluno(String nome, int idade, String matricula) {
        // O super() DEVE ser a primeira linha do construtor
        super(nome, idade); 
        this.matricula = matricula;
    }
}
/* 2. Crie uma classe Pessoa com os atributos nome e idade. Depois, crie a 
subclasse Aluno que herda de Pessoa e adiciona o atributo matricula.  Crie 
um construtor para Aluno que receba todos os dados e utilize super() para 
inicializar nome e idade.  Instancie um objeto de Aluno e mostre suas 
informações. */