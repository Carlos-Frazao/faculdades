package model.tabuleiro;

import model.enums.EstadoCelula;
import model.navios.Navio;

public class Celula {
    private EstadoCelula estado;
    private Navio navio; // Pode ser null se for só água

    public Celula() {
        this.estado = EstadoCelula.AGUA;
        this.navio = null;
    }

    public EstadoCelula getEstado() { return estado; }
    public void setEstado(EstadoCelula estado) { this.estado = estado; }

    public Navio getNavio() { return navio; }
    public void setNavio(Navio navio) { this.navio = navio; }
}