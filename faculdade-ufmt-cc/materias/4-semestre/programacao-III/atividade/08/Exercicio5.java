import javax.swing.*;
import java.awt.*;

public class Exercicio5 extends JFrame {
    public Exercicio5() {
        setTitle("Cadastro");
        setSize(300, 200);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Painel central para o formulário
        JPanel painelCampos = new JPanel(new GridLayout(3, 2, 5, 5));
        JTextField txtNome = new JTextField();
        JTextField txtEmail = new JTextField();
        JTextField txtTel = new JTextField();
        
        painelCampos.add(new JLabel("Nome:")); painelCampos.add(txtNome);
        painelCampos.add(new JLabel("E-mail:")); painelCampos.add(txtEmail);
        painelCampos.add(new JLabel("Telefone:")); painelCampos.add(txtTel);

        // Painel inferior para os botões
        JPanel painelBotoes = new JPanel(new FlowLayout());
        JButton btnSalvar = new JButton("Salvar");
        JButton btnLimpar = new JButton("Limpar");

        btnSalvar.addActionListener(e -> {
            String dados = "Nome: " + txtNome.getText() + "\nE-mail: " + txtEmail.getText() + "\nTel: " + txtTel.getText();
            JOptionPane.showMessageDialog(this, dados, "Dados Salvos", JOptionPane.INFORMATION_MESSAGE);
        });

        btnLimpar.addActionListener(e -> {
            txtNome.setText(""); 
            txtEmail.setText(""); 
            txtTel.setText("");
        });

        painelBotoes.add(btnSalvar); 
        painelBotoes.add(btnLimpar);

        add(painelCampos, BorderLayout.CENTER);
        add(painelBotoes, BorderLayout.SOUTH);

        setLocationRelativeTo(null);
        setVisible(true);
    }
    public static void main(String[] args) { new Exercicio5(); }
}