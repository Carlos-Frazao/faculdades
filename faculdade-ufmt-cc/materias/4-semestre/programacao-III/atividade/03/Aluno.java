public class Aluno {
    
    // Tornando os atributos privados
    private String nome;
    private int idade;
    private String matricula;

    // Construtor vazio
    public Aluno() {
    }

    // Métodos GET e SET para cada atributo

    // NOME
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    // IDADE
    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    // MATRÍCULA
    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    // Função principal para testar
    public static void main(String[] args) {
        // Criando o objeto aluno
        Aluno meuAluno = new Aluno();

        // Métodos de modificação (SET)
        meuAluno.setNome("Carlos Silva");
        meuAluno.setIdade(21);
        meuAluno.setMatricula("2023055");

        // Métodos de acesso (GET) e imprimindo
        System.out.println("--- Dados do Aluno ---");
        System.out.println("Nome: " + meuAluno.getNome());
        System.out.println("Idade: " + meuAluno.getIdade());
        System.out.println("Matrícula: " + meuAluno.getMatricula());
        
        // Modificando um dado para testar
        meuAluno.setIdade(22);
        System.out.println("\nIdade atualizada para: " + meuAluno.getIdade());
    }
}
/* 3. Modifique a classe Aluno do exercício anterior para:  Tornar os atributos 
privados.  Criar métodos get e set para todos os atributos.  No método 
main, teste os métodos de acesso e modificação */