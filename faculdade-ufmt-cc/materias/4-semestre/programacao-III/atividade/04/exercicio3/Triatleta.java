package exercicio3;

public class Triatleta implements Corredor, Nadador, Ciclista {
    private String nome;

    public Triatleta(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    @Override
    public void correr() {
        System.out.println(nome + " está correndo na etapa de atletismo!");
    }

    @Override
    public void nadar() {
        System.out.println(nome + " está nadando na etapa de águas abertas!");
    }

    @Override
    public void pedalar() {
        System.out.println(nome + " está pedalando na etapa de ciclismo!");
    }

    public void mostrarModalidades() {
        System.out.println("Modalidades praticadas por " + nome + ": Natação, Ciclismo e Corrida.");
    }
}
