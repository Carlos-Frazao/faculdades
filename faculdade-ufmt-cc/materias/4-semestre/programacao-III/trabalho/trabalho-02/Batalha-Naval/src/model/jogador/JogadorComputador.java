package model.jogador;

import model.tabuleiro.Posicao;
import java.util.Random;

public class JogadorComputador extends Jogador {
    private Random random;

    public JogadorComputador(String nome) {
        super(nome);
        this.random = new Random();
    }

    @Override
    public Posicao escolherAlvo() {
        int linha = random.nextInt(10);
        int coluna = random.nextInt(10);
        return new Posicao(linha, coluna);
    }
}