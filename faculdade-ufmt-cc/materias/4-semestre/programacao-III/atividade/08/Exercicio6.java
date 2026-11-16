import javax.swing.*;
import java.awt.*;

public class Exercicio6 extends JFrame {
    private JLabel lblTexto;
    private JCheckBox chkNegrito, chkItalico;
    private JRadioButton rbPequeno, rbMedio, rbGrande;

    public Exercicio6() {
        setTitle("Preferências");
        setSize(400, 200);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        lblTexto = new JLabel("Texto de Exemplo", SwingConstants.CENTER);
        lblTexto.setFont(new Font("Arial", Font.PLAIN, 14));
        add(lblTexto, BorderLayout.CENTER);

        JPanel painelControles = new JPanel(new FlowLayout());
        
        chkNegrito = new JCheckBox("Negrito");
        chkItalico = new JCheckBox("Itálico");
        
        rbPequeno = new JRadioButton("Pequeno (10)");
        rbMedio = new JRadioButton("Médio (14)", true);
        rbGrande = new JRadioButton("Grande (20)");
        
        // Agrupa os RadioButtons para que apenas um seja marcado por vez
        ButtonGroup bgTamanho = new ButtonGroup();
        bgTamanho.add(rbPequeno); bgTamanho.add(rbMedio); bgTamanho.add(rbGrande);

        // Dispara a função sempre que clicarmos em qualquer opção
        java.awt.event.ActionListener listener = e -> atualizarFonte();
        chkNegrito.addActionListener(listener);
        chkItalico.addActionListener(listener);
        rbPequeno.addActionListener(listener);
        rbMedio.addActionListener(listener);
        rbGrande.addActionListener(listener);

        painelControles.add(chkNegrito); painelControles.add(chkItalico);
        painelControles.add(rbPequeno); painelControles.add(rbMedio); painelControles.add(rbGrande);

        add(painelControles, BorderLayout.SOUTH);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void atualizarFonte() {
        int estilo = Font.PLAIN;
        if (chkNegrito.isSelected()) estilo |= Font.BOLD;
        if (chkItalico.isSelected()) estilo |= Font.ITALIC;

        int tamanho = 14;
        if (rbPequeno.isSelected()) tamanho = 10;
        else if (rbGrande.isSelected()) tamanho = 20;

        lblTexto.setFont(new Font("Arial", estilo, tamanho));
    }
    public static void main(String[] args) { new Exercicio6(); }
}