package visao;

import controle.Partida;
import model.enums.ResultadoTiro;
import model.excecoes.TiroRepetidoException;
import model.navios.Navio;
import model.tabuleiro.Posicao;
import model.tabuleiro.Tabuleiro;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;
import java.awt.GridLayout;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;

public class TelaJogo extends JFrame {
    private Partida partida;
    private BotaoCelula[][] botoesComputador;
    private BotaoCelula[][] botoesHumano;
    
    // Contadores para o placar
    private int naviosAfundadosPC = 0;
    private int naviosAfundadosHumano = 0;
    private final int TOTAL_NAVIOS = 6;
    
    // Labels do placar
    private JLabel lblPlacarHumano;
    private JLabel lblPlacarPC;

    public TelaJogo(Partida partidaPronta) {
        this.partida = partidaPronta;
        this.botoesComputador = new BotaoCelula[10][10];
        this.botoesHumano = new BotaoCelula[10][10];

        this.setTitle("Batalha Naval - Combate");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(new BorderLayout(0, 10)); 

        // --- PAINEL DO PLACAR (NORTE) ---
        JPanel painelPlacar = new JPanel(new GridLayout(1, 2));
        
        lblPlacarHumano = new JLabel("Seus navios perdidos: 0/6", SwingConstants.CENTER);
        lblPlacarHumano.setFont(new Font("Arial", Font.BOLD, 14));
        lblPlacarHumano.setForeground(Color.RED);
        
        lblPlacarPC = new JLabel("Navios inimigos afundados: 0/6", SwingConstants.CENTER);
        lblPlacarPC.setFont(new Font("Arial", Font.BOLD, 14));
        lblPlacarPC.setForeground(new Color(0, 100, 0));

        painelPlacar.add(lblPlacarHumano);
        painelPlacar.add(lblPlacarPC);
        this.add(painelPlacar, BorderLayout.NORTH);

        // --- PAINEL DOS TABULEIROS (CENTRO) ---
        JPanel painelCentral = new JPanel(new GridLayout(1, 2, 20, 0));

        JPanel painelEsquerdo = new JPanel(new BorderLayout());
        painelEsquerdo.add(new JLabel("Sua Frota", SwingConstants.CENTER), BorderLayout.NORTH);
        JPanel gridHumano = new JPanel(new GridLayout(10, 10));
        
        JPanel painelDireito = new JPanel(new BorderLayout());
        painelDireito.add(new JLabel("Frota Inimiga (Ataque aqui)", SwingConstants.CENTER), BorderLayout.NORTH);
        JPanel gridPC = new JPanel(new GridLayout(10, 10));

        for (int l = 0; l < 10; l++) {
            for (int c = 0; c < 10; c++) {
                BotaoCelula botHumano = new BotaoCelula(l, c);
                botHumano.setBackground(new Color(173, 216, 230)); 
                botHumano.setEnabled(false); 
                botoesHumano[l][c] = botHumano;
                gridHumano.add(botHumano);

                BotaoCelula botPC = new BotaoCelula(l, c);
                botPC.setBackground(new Color(173, 216, 230));
                botoesComputador[l][c] = botPC;
                botPC.addActionListener(e -> atirarNoComputador(botPC));
                gridPC.add(botPC);
            }
        }

        // Pinta os seus barcos de cinza puxando os dados da tela anterior
        for (int l = 0; l < 10; l++) {
            for (int c = 0; c < 10; c++) {
                if (this.partida.getHumano().getMeuTabuleiro().getMatriz()[l][c].getNavio() != null) {
                    botoesHumano[l][c].setBackground(Color.GRAY);
                }
            }
        }

        painelEsquerdo.add(gridHumano, BorderLayout.CENTER);
        painelDireito.add(gridPC, BorderLayout.CENTER);

        painelCentral.add(painelEsquerdo);
        painelCentral.add(painelDireito);
        
        this.add(painelCentral, BorderLayout.CENTER);

        this.pack();
        this.setLocationRelativeTo(null);
        this.setVisible(true);
    }

    private void atirarNoComputador(BotaoCelula botao) {
        int l = botao.getLinha();
        int c = botao.getColuna();
        
        try {
            ResultadoTiro resultado = partida.getComputador().getMeuTabuleiro().receberTiro(new Posicao(l, c));
            
            if (resultado == ResultadoTiro.AGUA) {
                botao.setText("X");
                botao.setForeground(Color.DARK_GRAY);
                botao.setFont(new Font("Arial", Font.BOLD, 20)); 
            } else if (resultado == ResultadoTiro.ACERTO) {
                botao.setBackground(Color.RED); 
            } else if (resultado == ResultadoTiro.AFUNDOU) {
                pintarNavioAfundado(partida.getComputador().getMeuTabuleiro(), botoesComputador, l, c);
                naviosAfundadosPC++;
                lblPlacarPC.setText("Navios inimigos afundados: " + naviosAfundadosPC + "/" + TOTAL_NAVIOS);
                JOptionPane.showMessageDialog(this, "Fogo! Você afundou um navio inimigo!");
                verificarFimDeJogo();
            }
            botao.setEnabled(false); 

            turnoDoComputador();

        } catch (TiroRepetidoException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Aviso", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void turnoDoComputador() {
        boolean tiroValido = false;
        
        while (!tiroValido) {
            try {
                Posicao alvoPC = partida.getComputador().escolherAlvo();
                int l = alvoPC.getLinha();
                int c = alvoPC.getColuna();
                
                ResultadoTiro resultado = partida.getHumano().getMeuTabuleiro().receberTiro(alvoPC);
                BotaoCelula botao = botoesHumano[l][c];
                
                if (resultado == ResultadoTiro.AGUA) {
                    botao.setText("X");
                    botao.setForeground(Color.DARK_GRAY);
                    botao.setFont(new Font("Arial", Font.BOLD, 20));
                } else if (resultado == ResultadoTiro.ACERTO) {
                    botao.setBackground(Color.RED); 
                } else if (resultado == ResultadoTiro.AFUNDOU) {
                    pintarNavioAfundado(partida.getHumano().getMeuTabuleiro(), botoesHumano, l, c);
                    naviosAfundadosHumano++;
                    lblPlacarHumano.setText("Seus navios perdidos: " + naviosAfundadosHumano + "/" + TOTAL_NAVIOS);
                    JOptionPane.showMessageDialog(this, "Cuidado! O PC afundou um dos seus navios!");
                    verificarFimDeJogo();
                }
                
                tiroValido = true; 
                
            } catch (TiroRepetidoException e) {
                // Silencioso, repete o sorteio se acertar o mesmo lugar
            }
        }
    }
    
    // Checa quem chegou a 6 navios afundados primeiro
    private void verificarFimDeJogo() {
        if (naviosAfundadosPC == TOTAL_NAVIOS) {
            JOptionPane.showMessageDialog(this, "VITÓRIA! Você destruiu toda a frota inimiga!", "Fim de Jogo", JOptionPane.INFORMATION_MESSAGE);
            System.exit(0); 
        } else if (naviosAfundadosHumano == TOTAL_NAVIOS) {
            JOptionPane.showMessageDialog(this, "DERROTA! O Computador destruiu sua frota.", "Fim de Jogo", JOptionPane.ERROR_MESSAGE);
            System.exit(0); 
        }
    }
    // Modificação: Destaca os navios afundados com uma cor única
    // Função pintar o barco afundado depois.
    // Pinta todas as células do navio que acabou de afundar de preto
    private void pintarNavioAfundado(Tabuleiro tabuleiro, BotaoCelula[][] botoes, int linha, int coluna) {
        Navio navioAfundado = tabuleiro.getMatriz()[linha][coluna].getNavio();
        if (navioAfundado == null) return;

        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                if (tabuleiro.getMatriz()[i][j].getNavio() == navioAfundado) {
                    botoes[i][j].setBackground(Color.PINK);
                }
            }
        }
    }
}
