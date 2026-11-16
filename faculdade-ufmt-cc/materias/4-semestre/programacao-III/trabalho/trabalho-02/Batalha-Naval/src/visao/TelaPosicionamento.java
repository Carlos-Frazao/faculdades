package visao;

import controle.Partida;
import model.enums.Orientacao;
import model.navios.*;
import model.tabuleiro.Posicao;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.SwingConstants;
import javax.swing.JOptionPane;
import javax.swing.BorderFactory;
import java.awt.GridLayout;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;

public class TelaPosicionamento extends JFrame {
    private Partida partida;
    private BotaoCelula[][] botoesHumano;
    
    // Variáveis de controle para o clique manual
    private Navio navioSelecionado = null;
    private Orientacao orientacaoAtual = Orientacao.HORIZONTAL;
    private int naviosColocados = 0;
    private final int TOTAL_NAVIOS = 6;
    
    private JButton btnJogar;
    private JButton btnSelecionadoAtual = null;

    public TelaPosicionamento() {
        this.partida = new Partida("Elliot");
        this.botoesHumano = new BotaoCelula[10][10];

        this.setTitle("Batalha Naval - Posicione sua Frota");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(new BorderLayout());

        JLabel titulo = new JLabel("Selecione o navio, a rotação e clique no tabuleiro", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 16));
        this.add(titulo, BorderLayout.NORTH);

        // Grid Central
        JPanel painelGrid = new JPanel(new GridLayout(10, 10));
        for (int l = 0; l < 10; l++) {
            for (int c = 0; c < 10; c++) {
                BotaoCelula botao = new BotaoCelula(l, c);
                botao.setBackground(new Color(173, 216, 230));
                botoesHumano[l][c] = botao;
                
                // Adiciona o ouvinte de clique no grid
                botao.addActionListener(e -> tentarPosicionarNavio(botao));
                painelGrid.add(botao);
            }
        }
        this.add(painelGrid, BorderLayout.CENTER);

        // Painel Lateral (Menu de Navios)
        JPanel painelLateral = new JPanel(new GridLayout(9, 1, 5, 5));
        painelLateral.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JButton btnGirar = new JButton("Girar: HORIZONTAL");
        btnGirar.setBackground(Color.LIGHT_GRAY);
        btnGirar.addActionListener(e -> {
            orientacaoAtual = (orientacaoAtual == Orientacao.HORIZONTAL) ? Orientacao.VERTICAL : Orientacao.HORIZONTAL;
            btnGirar.setText("Girar: " + orientacaoAtual);
        });
        
        painelLateral.add(btnGirar);
        painelLateral.add(new JLabel("Frota Disponível:", SwingConstants.CENTER));

        criarBotaoNavio(painelLateral, "Porta-Aviões (5)", new PortaAvioes());
        criarBotaoNavio(painelLateral, "Encouraçado (4)", new Encouracado());
        criarBotaoNavio(painelLateral, "Cruzador 1 (3)", new Cruzador());
        criarBotaoNavio(painelLateral, "Cruzador 2 (3)", new Cruzador());
        criarBotaoNavio(painelLateral, "Submarino 1 (2)", new Submarino());
        criarBotaoNavio(painelLateral, "Submarino 2 (2)", new Submarino());

        this.add(painelLateral, BorderLayout.EAST);

        // Rodapé
        JPanel painelBotoes = new JPanel();
        JButton btnEmbaralhar = new JButton("Embaralhar Tudo");
        btnJogar = new JButton("Jogar");
        btnJogar.setEnabled(false);

        btnEmbaralhar.addActionListener(e -> embaralharTudo());
        btnJogar.addActionListener(e -> {
            new TelaJogo(this.partida);
            this.dispose();
        });

        painelBotoes.add(btnEmbaralhar);
        painelBotoes.add(btnJogar);
        this.add(painelBotoes, BorderLayout.SOUTH);

        this.pack();
        this.setLocationRelativeTo(null);
        this.setVisible(true);
    }

    private void criarBotaoNavio(JPanel painel, String texto, Navio navio) {
        JButton btn = new JButton(texto);
        btn.addActionListener(e -> {
            if (naviosColocados >= TOTAL_NAVIOS) return; 
            
            navioSelecionado = navio;
            if (btnSelecionadoAtual != null) {
                btnSelecionadoAtual.setBackground(null); // Remove a seleção do anterior
            }
            btn.setBackground(Color.YELLOW); // Destaca o botão atual
            btnSelecionadoAtual = btn;
        });
        painel.add(btn);
    }

    private void tentarPosicionarNavio(BotaoCelula botao) {
        if (naviosColocados >= TOTAL_NAVIOS) return; // Trava se já colocou todos

        if (navioSelecionado == null) {
            JOptionPane.showMessageDialog(this, "Selecione um navio na lista ao lado primeiro!");
            return;
        }

        try {
            partida.getHumano().getMeuTabuleiro().posicionarNavio(
                navioSelecionado, 
                new Posicao(botao.getLinha(), botao.getColuna()), 
                orientacaoAtual
            );
            
            atualizarCoresGrid();
            
            // Desativa o botão do navio usado
            btnSelecionadoAtual.setEnabled(false);
            btnSelecionadoAtual.setBackground(null);
            
            navioSelecionado = null;
            btnSelecionadoAtual = null;
            naviosColocados++;
            
            if (naviosColocados == TOTAL_NAVIOS) {
                btnJogar.setEnabled(true);
                partida.getComputador().posicionarFrotaAleatoria();
                JOptionPane.showMessageDialog(this, "Frota posicionada com sucesso! Clique em Jogar.");
            }

        } catch (Exception ex) {
            // O tratamento de erro (PosicaoInvalidaException) que fizemos lá no backend vai ser capturado aqui!
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Posição Inválida", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void atualizarCoresGrid() {
        for (int l = 0; l < 10; l++) {
            for (int c = 0; c < 10; c++) {
                if (partida.getHumano().getMeuTabuleiro().getMatriz()[l][c].getNavio() != null) {
                    botoesHumano[l][c].setBackground(Color.GRAY);
                } else {
                    botoesHumano[l][c].setBackground(new Color(173, 216, 230));
                }
            }
        }
    }

    private void embaralharTudo() {
        this.partida = new Partida("Elliot");
        this.partida.getHumano().posicionarFrotaAleatoria();
        this.partida.getComputador().posicionarFrotaAleatoria();
        atualizarCoresGrid();
        
        naviosColocados = TOTAL_NAVIOS;
        btnJogar.setEnabled(true);
        JOptionPane.showMessageDialog(this, "Frota gerada automaticamente! Pode clicar em Jogar.");
    }
}