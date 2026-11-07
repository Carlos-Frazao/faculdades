import java.util.HashMap;
import java.util.Scanner;

public class ControleEstoque {
    public static void main(String[] args) {
        HashMap<String, Integer> estoque = new HashMap<>();
        Scanner scan = new Scanner(System.in);
        int opcao;
        
        do {
            System.out.println("\n--- Estoque backend ---");
            System.out.println("1 - Cadastrar produto");
            System.out.println("2 - Consultar quantidade");
            System.out.println("3 - Atualizar quantidade");
            System.out.println("4 - Remover produto");
            System.out.println("5 - Ver tudo");
            System.out.println("0 - Sair");
            System.out.print("Opção: ");
            opcao = Integer.parseInt(scan.nextLine());
            
            switch (opcao) {
                case 1:
                    System.out.print("Nome da mercadoria: ");
                    String prod = scan.nextLine();
                    System.out.print("Quantidade inicial: ");
                    estoque.put(prod, Integer.parseInt(scan.nextLine()));
                    break;
                case 2:
                    System.out.print("Produto pra consultar: ");
                    String busca = scan.nextLine();
                    if (estoque.containsKey(busca)) {
                        System.out.println(">> Qtd: " + estoque.get(busca));
                    } else {
                        System.out.println(">> Produto não tá no estoque.");
                    }
                    break;
                case 3:
                    System.out.print("Atualizar qual produto? ");
                    String att = scan.nextLine();
                    if (estoque.containsKey(att)) {
                        System.out.print("Lançar nova qtd: ");
                        estoque.put(att, Integer.parseInt(scan.nextLine()));
                    } else {
                        System.out.println(">> Produto inexistente.");
                    }
                    break;
                case 4:
                    System.out.print("Remover: ");
                    String rem = scan.nextLine();
                    if (estoque.remove(rem) != null) System.out.println(">> Removido.");
                    else System.out.println(">> Produto inexistente.");
                    break;
                case 5:
                    System.out.println(">> DB atual: " + estoque);
                    break;
            }
        } while (opcao != 0);
        scan.close();
    }
}

/* 6. Controle de Estoque

Implemente um controle simples de estoque usando HashMap<String, Integer>, no qual a chave é
o nome do produto e o valor é a quantidade disponível.

Crie um menu com as opções:

• Cadastrar um produto e sua quantidade.

• Consultar a quantidade de um produto.

• Atualizar a quantidade de um produto.

• Remover um produto.

• Exibir todos os produtos cadastrados.

Utilize métodos apropriados de Map e trate o caso de consulta ou remoção de um produto
inexistente. */