package controle;

import model.jogador.JogadorComputador;
import model.jogador.JogadorHumano;

public class Partida {
    private JogadorHumano humano;
    private JogadorComputador computador;
    private boolean turnoDoHumano; // true = tua vez, false = vez do PC

    public Partida(String nomeJogador) {
        this.humano = new JogadorHumano(nomeJogador);
        this.computador = new JogadorComputador("PC (Nível Fácil)");
        this.turnoDoHumano = true; // O humano tem a vantagem de começar
    }

    public JogadorHumano getHumano() {
        return humano;
    }

    public JogadorComputador getComputador() {
        return computador;
    }

    public boolean isTurnoDoHumano() {
        return turnoDoHumano;
    }

    // Alterna a vez de jogar
    public void passarTurno() {
        this.turnoDoHumano = !this.turnoDoHumano;
    }
}