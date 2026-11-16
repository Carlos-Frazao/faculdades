package model.jogador;

import model.tabuleiro.Posicao;
import model.tabuleiro.Tabuleiro;

public abstract class Jogador {
    protected String nome;
    protected Tabuleiro meuTabuleiro;

    public Jogador(String nome) {
        this.nome = nome;
        this.meuTabuleiro = new Tabuleiro();
    }

    public String getNome() { 
        return nome; 
    }
    
    public Tabuleiro getMeuTabuleiro() { 
        return meuTabuleiro; 
    }

    // Método polimórfico que cada tipo de jogador vai implementar à sua maneira
    public abstract Posicao escolherAlvo();
    
    public void posicionarFrotaAleatoria() {
        model.navios.Navio[] frota = {
            new model.navios.PortaAvioes(),
            new model.navios.Encouracado(),
            new model.navios.Cruzador(), 
            new model.navios.Cruzador(),
            new model.navios.Submarino(), 
            new model.navios.Submarino()
        };
        java.util.Random random = new java.util.Random();

        for (model.navios.Navio navio : frota) {
            boolean posicionado = false;
            while (!posicionado) {
                int linha = random.nextInt(10);
                int coluna = random.nextInt(10);
                model.enums.Orientacao orientacao = random.nextBoolean() ? 
                    model.enums.Orientacao.HORIZONTAL : model.enums.Orientacao.VERTICAL;

                try {
                    meuTabuleiro.posicionarNavio(navio, new model.tabuleiro.Posicao(linha, coluna), orientacao);
                    posicionado = true; 
                } catch (Exception e) {}
            }
        }
    }
}