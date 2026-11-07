import java.util.ArrayList;
import java.util.Scanner;

public class CatalogoLivros {
    public static void main(String[] args) {
        ArrayList<String> livros = new ArrayList<>();
        Scanner scan = new Scanner(System.in);
        int opcao;
        
        do {
            System.out.println("\n--- Catálogo ---");
            System.out.println("1 - Add livro");
            System.out.println("2 - Listar todos");
            System.out.println("3 - Pesquisar título");
            System.out.println("4 - Remover por índice");
            System.out.println("0 - Sair");
            System.out.print("Escolhe aí: ");
            opcao = Integer.parseInt(scan.nextLine());
            
            switch (opcao) {
                case 1:
                    System.out.print("Nome do livro: ");
                    livros.add(scan.nextLine());
                    System.out.println(">> Adicionado!");
                    break;
                case 2:
                    System.out.println("\nAcervo:");
                    for (int i = 0; i < livros.size(); i++) {
                        System.out.println(i + " - " + livros.get(i));
                    }
                    break;
                case 3:
                    System.out.print("Pesquisar título: ");
                    String busca = scan.nextLine();
                    if (livros.contains(busca)) {
                        System.out.println(">> Achei! Índice: " + livros.indexOf(busca));
                    } else {
                        System.out.println(">> Título não encontrado.");
                    }
                    break;
                case 4:
                    System.out.print("Qual o índice pra deletar? ");
                    int idx = Integer.parseInt(scan.nextLine());
                    if (idx >= 0 && idx < livros.size()) {
                        System.out.println(">> Removido: " + livros.remove(idx));
                    } else {
                        System.out.println(">> Índice inválido, fora do alcance da lista.");
                    }
                    break;
            }
        } while (opcao != 0);
        scan.close();
    }
}

/* 4. Catálogo de Livros

Crie um pequeno catálogo de livros utilizando ArrayList<String>. Cada elemento deve representar
o título de um livro.

Implemente um menu que permita ao usuário:

• Adicionar um livro.

• Listar todos os livros com seus índices.

• Pesquisar um título informado.

• Remover um livro pelo índice, verificando se o índice é válido.

Ao finalizar cada operação, mostre uma mensagem indicando o resultado. */