import javax.swing.*;
import java.awt.GridLayout;

public class Exercicio3 extends JFrame {
    public Exercicio3() {
        setTitle("Calculadora");
        setSize(300, 200);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new GridLayout(5, 2, 5, 5));

        JTextField txtNum1 = new JTextField();
        JTextField txtNum2 = new JTextField();
        JComboBox<String> comboOp = new JComboBox<>(new String[]{"Somar", "Subtrair", "Multiplicar", "Dividir"});
        JCheckBox chkPopup = new JCheckBox("Mostrar em Popup");
        JButton btnCalcular = new JButton("Calcular");
        JLabel lblResultado = new JLabel("Resultado: ");

        add(new JLabel("Número 1:")); add(txtNum1);
        add(new JLabel("Número 2:")); add(txtNum2);
        add(new JLabel("Operação:")); add(comboOp);
        add(chkPopup); add(btnCalcular);
        add(lblResultado);

        btnCalcular.addActionListener(e -> {
            try {
                double n1 = Double.parseDouble(txtNum1.getText());
                double n2 = Double.parseDouble(txtNum2.getText());
                double res = 0;
                String op = comboOp.getSelectedItem().toString();

                if (op.equals("Somar")) res = n1 + n2;
                else if (op.equals("Subtrair")) res = n1 - n2;
                else if (op.equals("Multiplicar")) res = n1 * n2;
                else if (op.equals("Dividir")) {
                    if (n2 == 0) throw new ArithmeticException("Divisão por zero!");
                    res = n1 / n2;
                }

                String msg = "Resultado: " + res;
                if (chkPopup.isSelected()) {
                    JOptionPane.showMessageDialog(this, msg);
                } else {
                    lblResultado.setText(msg);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Digite números válidos!", "Erro", JOptionPane.ERROR_MESSAGE);
            } catch (ArithmeticException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
            }
        });

        setLocationRelativeTo(null);
        setVisible(true);
    }
    public static void main(String[] args) { new Exercicio3(); }
}