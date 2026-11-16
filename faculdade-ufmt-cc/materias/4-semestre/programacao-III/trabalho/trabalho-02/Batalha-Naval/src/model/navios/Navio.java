package model.navios;

public abstract class Navio {
    private String nome;
    private int tamanho;
    private int partesAtingidas;

    public Navio(String nome, int tamanho) {
        this.nome = nome;
        this.tamanho = tamanho;
        this.partesAtingidas = 0;
    }

    // Se o navio tomou um tiro, incrementamos o dano
    public void registrarAcerto() {
        this.partesAtingidas++;
    }

    // Regra de negócio: afundou se o dano for igual ao tamanho[cite: 124]
    public boolean estaAfundado() {
        return this.partesAtingidas >= this.tamanho;
    }

    public String getNome() {
        return nome;
    }

    public int getTamanho() {
        return tamanho;
    }
}