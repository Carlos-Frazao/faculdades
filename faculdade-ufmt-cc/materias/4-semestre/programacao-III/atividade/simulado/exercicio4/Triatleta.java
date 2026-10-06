package exercicio4;

// Classe concreta Triatleta herdando de classe base e implementando as 3 interfaces
public class Triatleta extends Atleta implements Corredor, Nadador, Ciclista {

    public Triatleta(String nome) {
        super(nome);
    }

    @Override
    public void correr() {
        System.out.println(nome + " está correndo.");
    }

    @Override
    public void nadar() {
        System.out.println(nome + " está nadando.");
    }

    @Override
    public void pedalar() {
        System.out.println(nome + " está pedalando.");
    }

    public static void main(String[] args) {
        Triatleta t = new Triatleta("Carlos");
        t.nadar();
        t.pedalar();
        t.correr();
        System.out.println("Nível de acesso do sistema: " + NivelAcesso.ADMIN);
    }
}