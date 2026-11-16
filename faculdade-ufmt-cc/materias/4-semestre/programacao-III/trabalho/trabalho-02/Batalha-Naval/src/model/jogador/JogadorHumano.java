package model.jogador;

import model.tabuleiro.Posicao;

public class JogadorHumano extends Jogador {

    public JogadorHumano(String nome) {
        super(nome);
    }

    @Override
    public Posicao escolherAlvo() {
        // Na interface gráfica, a posição vem do clique do rato.
        // Retornamos null temporariamente, pois a View/Controller assumirão este papel.
        return null; 
    }
}