import javax.swing.*;
import java.awt.BorderLayout;

public class Exercicio7 extends JFrame {
    public Exercicio7() {
        setTitle("Menu App");
        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JTextField txtAcao = new JTextField("Nenhuma ação selecionada");
        txtAcao.setEditable(false);
        add(txtAcao, BorderLayout.SOUTH);

        // Criando a barra superior
        JMenuBar menuBar = new JMenuBar();
        
        JMenu menuArquivo = new JMenu("Arquivo");
        JMenuItem itemNovo = new JMenuItem("Novo");
        JMenu submenuAbrir = new JMenu("Abrir");
        JMenuItem itemSair = new JMenuItem("Sair");
        
        submenuAbrir.add(new JMenuItem("Projeto..."));
        submenuAbrir.add(new JMenuItem("Arquivo Local..."));
        
        menuArquivo.add(itemNovo);
        menuArquivo.add(submenuAbrir);
        menuArquivo.addSeparator(); // Linha divisória
        menuArquivo.add(itemSair);

        JMenu menuAjuda = new JMenu("Ajuda");
        JMenuItem itemSobre = new JMenuItem("Sobre");
        menuAjuda.add(itemSobre);

        menuBar.add(menuArquivo);
        menuBar.add(menuAjuda);
        setJMenuBar(menuBar);

        // Ações de clique nos itens do menu
        itemNovo.addActionListener(e -> txtAcao.setText("Arquivo -> Novo clicado"));
        itemSobre.addActionListener(e -> txtAcao.setText("Ajuda -> Sobre clicado"));
        
        itemSair.addActionListener(e -> {
            int resp = JOptionPane.showConfirmDialog(this, "Deseja realmente sair?", "Confirmar", JOptionPane.YES_NO_OPTION);
            if (resp == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        });

        setLocationRelativeTo(null);
        setVisible(true);
    }
    public static void main(String[] args) { new Exercicio7(); }
}