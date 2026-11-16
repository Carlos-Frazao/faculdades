package model.tabuleiro;

import model.enums.EstadoCelula;
import model.enums.Orientacao;
import model.enums.ResultadoTiro;
import model.navios.Navio;
import model.excecoes.PosicaoInvalidaException;
import model.excecoes.TiroRepetidoException;

public class Tabuleiro {
    private Celula[][] matriz;
    private final int TAMANHO = 10;

    public Tabuleiro() {
        matriz = new Celula[TAMANHO][TAMANHO];
        for (int linha = 0; linha < TAMANHO; linha++) {
            for (int coluna = 0; coluna < TAMANHO; coluna++) {
                matriz[linha][coluna] = new Celula();
            }
        }
    }

    // LÓGICA DE VALIDAÇÃO E INSERÇÃO
    public void posicionarNavio(Navio navio, Posicao inicio, Orientacao orientacao) throws PosicaoInvalidaException {
        int linhaAtual = inicio.getLinha();
        int colunaAtual = inicio.getColuna();
        int tamanho = navio.getTamanho();

        // Validar se o navio sai dos limites do tabuleiro
        if (orientacao == Orientacao.HORIZONTAL && (colunaAtual + tamanho > TAMANHO)) {
            throw new PosicaoInvalidaException("Erro: O navio sai fora do tabuleiro na horizontal!");
        }
        if (orientacao == Orientacao.VERTICAL && (linhaAtual + tamanho > TAMANHO)) {
            throw new PosicaoInvalidaException("Erro: O navio sai fora do tabuleiro na vertical!");
        }

        // Validar se já existe algum navio no caminho (colisão)
        for (int i = 0; i < tamanho; i++) {
            int l = (orientacao == Orientacao.VERTICAL) ? linhaAtual + i : linhaAtual;
            int c = (orientacao == Orientacao.HORIZONTAL) ? colunaAtual + i : colunaAtual;
            
            if (matriz[l][c].getEstado() != EstadoCelula.AGUA) {
                throw new PosicaoInvalidaException("Erro: Já existe um navio nesta posição (" + l + "," + c + ").");
            }
        }

        

        // Se passou nas validações, desenhamos o navio na matriz!
        for (int i = 0; i < tamanho; i++) {
            int l = (orientacao == Orientacao.VERTICAL) ? linhaAtual + i : linhaAtual;
            int c = (orientacao == Orientacao.HORIZONTAL) ? colunaAtual + i : colunaAtual;
            
            matriz[l][c].setEstado(EstadoCelula.NAVIO_INTACTO);
            matriz[l][c].setNavio(navio);
        }
    }

    // LÓGICA PARA VERIFICAR O ESTADO DO TABULEIRO
    public ResultadoTiro receberTiro(Posicao alvo) throws TiroRepetidoException {
        int l = alvo.getLinha();
        int c = alvo.getColuna();
        Celula celulaAlvo = matriz[l][c];

        if (celulaAlvo.getEstado() == EstadoCelula.AGUA_ACERTADA || celulaAlvo.getEstado() == EstadoCelula.NAVIO_ACERTADO) {
            throw new TiroRepetidoException("Você já atirou nesta coordenada!");
        }

        if (celulaAlvo.getEstado() == EstadoCelula.AGUA) {
            celulaAlvo.setEstado(EstadoCelula.AGUA_ACERTADA);
            return ResultadoTiro.AGUA;
        }

        if (celulaAlvo.getEstado() == EstadoCelula.NAVIO_INTACTO) {
            celulaAlvo.setEstado(EstadoCelula.NAVIO_ACERTADO);
            Navio navioAtingido = celulaAlvo.getNavio();
            navioAtingido.registrarAcerto();

            if (navioAtingido.estaAfundado()) {
                return ResultadoTiro.AFUNDOU;
            }
            return ResultadoTiro.ACERTO;
        }

        return ResultadoTiro.AGUA;
    }

    public void imprimirNoTerminal() {
        System.out.println("  0 1 2 3 4 5 6 7 8 9");
        for (int linha = 0; linha < TAMANHO; linha++) {
            System.out.print(linha + " ");
            for (int coluna = 0; coluna < TAMANHO; coluna++) {
                EstadoCelula estado = matriz[linha][coluna].getEstado();
                if (estado == EstadoCelula.AGUA) {
                    System.out.print("~ ");
                } else if (estado == EstadoCelula.NAVIO_INTACTO) {
                    System.out.print("N ");
                } else if (estado == EstadoCelula.AGUA_ACERTADA) {
                    System.out.print("O ");
                } else if (estado == EstadoCelula.NAVIO_ACERTADO) {
                    System.out.print("X ");
                }
            }
            System.out.println();
        }
    }
    
    public Celula[][] getMatriz() { return matriz; }
}