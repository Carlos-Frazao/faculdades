package exercicio7.modelo;

import exercicio7.interfaces.Ciclista;
import exercicio7.interfaces.Corredor;
import exercicio7.interfaces.Nadador;

public class Triatleta extends Atleta implements Corredor, Nadador, Ciclista {

    public Triatleta(String nome, int idade, NivelAtleta nivel) {
        super(nome, idade, nivel);
    }

    @Override
    public void correr() {
        System.out.println(nome + " (Triatleta) está correndo na etapa final da prova!");
    }

    @Override
    public void nadar() {
        System.out.println(nome + " (Triatleta) está nadando na etapa inicial da prova!");
    }

    @Override
    public void pedalar() {
        System.out.println(nome + " (Triatleta) está pedalando na etapa intermediária da prova!");
    }

    @Override
    public void exibirModalidades() {
        System.out.println("Modalidades: Natação, Ciclismo e Corrida (Triatlo)");
    }
}
