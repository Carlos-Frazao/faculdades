import javax.swing.*;
import java.awt.GridLayout;

public class Exercicio2 extends JFrame {
    public Exercicio2() {
        setTitle("Login");
        setSize(250, 150);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new GridLayout(3, 2, 5, 5));

        JTextField txtUsuario = new JTextField();
        JPasswordField txtSenha = new JPasswordField();
        JButton btnEntrar = new JButton("Entrar");

        add(new JLabel("Usuário:")); add(txtUsuario);
        add(new JLabel("Senha:")); add(txtSenha);
        add(new JLabel("")); add(btnEntrar);

        btnEntrar.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "Bem-vindo, " + txtUsuario.getText() + "!");
        });

        setLocationRelativeTo(null);
        setVisible(true);
    }
    public static void main(String[] args) { new Exercicio2(); }
}