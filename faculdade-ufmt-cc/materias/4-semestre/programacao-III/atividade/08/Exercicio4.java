import javax.swing.*;
import java.awt.FlowLayout;

public class Exercicio4 extends JFrame {
    private int valor = 0;

    public Exercicio4() {
        setTitle("Contador");
        setSize(300, 100);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        JLabel lblValor = new JLabel("Valor: 0");
        JButton btnMais = new JButton("+1");
        JButton btnMenos = new JButton("-1");
        JButton btnZerar = new JButton("Zerar");

        btnMenos.setEnabled(false); // Já começa desabilitado no 0

        btnMais.addActionListener(e -> atualizarValor(1, lblValor, btnMenos));
        btnMenos.addActionListener(e -> atualizarValor(-1, lblValor, btnMenos));
        btnZerar.addActionListener(e -> atualizarValor(-valor, lblValor, btnMenos));

        add(lblValor); add(btnMais); add(btnMenos); add(btnZerar);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void atualizarValor(int mudanca, JLabel label, JButton btnMenos) {
        valor += mudanca;
        label.setText("Valor: " + valor);
        btnMenos.setEnabled(valor > 0);
    }
    public static void main(String[] args) { new Exercicio4(); }
}