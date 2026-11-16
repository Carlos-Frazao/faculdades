package visao;

import javax.swing.JButton;
import java.awt.Dimension;

public class BotaoCelula extends JButton {
    private int linha;
    private int coluna;

    public BotaoCelula(int linha, int coluna) {
        this.linha = linha;
        this.coluna = coluna;
        
        // Define um tamanho fixo em pixels para o botão ficar quadrado
        this.setPreferredSize(new Dimension(50, 50));
    }

    public int getLinha() { return linha; }
    public int getColuna() { return coluna; }
}