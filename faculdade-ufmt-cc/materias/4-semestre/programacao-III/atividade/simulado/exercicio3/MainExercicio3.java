package exercicio3;

public class MainExercicio3 {
    public static void main(String[] args) {
        // Testando Pessoa e Aluno
        Aluno aluno = new Aluno("Carlos", 21, "20261234");
        aluno.exibirDados();

        System.out.println("--- Teste de Polimorfismo ---");
        // Instanciando vetor de Animal com Cachorro e Gato
        Animal[] animais = new Animal[2];
        animais[0] = new Cachorro();
        animais[1] = new Gato();

        // Percorrendo o vetor e invocando emitirSom() polimorficamente
        for (Animal animal : animais) {
            animal.emitirSom();
        }
    }
}