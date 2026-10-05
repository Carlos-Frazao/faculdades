package exercicio7.modelo;

import exercicio7.interfaces.Corredor;

public class CorredorProfissional extends Atleta implements Corredor {

    public CorredorProfissional(String nome, int idade, NivelAtleta nivel) {
        super(nome, idade, nivel);
    }

    @Override
    public void correr() {
        System.out.println(nome + " (Corredor) está correndo em alta velocidade na pista!");
    }

    @Override
    public void exibirModalidades() {
        System.out.println("Modalidade: Corrida");
    }
}
