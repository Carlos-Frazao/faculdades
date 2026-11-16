import javax.swing.*;
import java.awt.FlowLayout;

public class Exercicio1 extends JFrame {
    public Exercicio1() {
        setTitle("Boas-vindas");
        setSize(300, 100);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        add(new JLabel("Olá! Bem-vindo ao sistema."));
        
        JButton btnFechar = new JButton("Fechar");
        btnFechar.addActionListener(e -> dispose()); // Fecha a janela
        add(btnFechar);

        setLocationRelativeTo(null);
        setVisible(true);
    }
    public static void main(String[] args) { new Exercicio1(); }
}