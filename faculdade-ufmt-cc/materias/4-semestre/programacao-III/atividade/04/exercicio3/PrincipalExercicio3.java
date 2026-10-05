package exercicio3;

public class PrincipalExercicio3 {
    public static void main(String[] args) {
        System.out.println("=== EXERCÍCIO 3: TRIATLETA E INTERFACES ===");

        Triatleta t1 = new Triatleta("Lucas Ferreira");
        Triatleta t2 = new Triatleta("Juliana Costa");

        t1.mostrarModalidades();
        t1.nadar();
        t1.pedalar();
        t1.correr();

        System.out.println("--------------------------------------------");

        t2.mostrarModalidades();
        t2.nadar();
        t2.pedalar();
        t2.correr();
    }
}
