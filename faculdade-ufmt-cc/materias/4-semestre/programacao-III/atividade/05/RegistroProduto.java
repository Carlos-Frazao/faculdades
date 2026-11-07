import java.util.Scanner;

public class RegistroProduto {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        
        try {
            System.out.print("Descrição do produto: ");
            String descricao = scan.nextLine();
            
            System.out.print("Preço: ");
            double preco = Double.parseDouble(scan.nextLine()); // Se digitar "dez", quebra aqui
            
            System.out.print("Quantidade: ");
            int qtd = Integer.parseInt(scan.nextLine());
            
            // Validação de regra de negócio
            if (preco < 0 || qtd < 0) {
                throw new IllegalArgumentException("Preço e quantidade não podem ser negativos.");
            }
            
            double total = preco * qtd;
            System.out.println("\n--- Resumo ---");
            System.out.println("Produto: " + descricao);
            System.out.println("Total em estoque: R$ " + total);
            
        } catch (NumberFormatException e) {
            System.out.println("Erro de Formato: Você digitou letras onde devia ser número.");
        } catch (IllegalArgumentException e) {
            System.out.println("Erro de Regra: " + e.getMessage());
        } finally {
            System.out.println("\nEncerrando programa de registro...");
            scan.close();
        }
    }
}

/* 6. Registro de Produto com Tratamento de Erros

Solicite descrição, preço e quantidade de um produto. Converta os dados numéricos digitados como
texto e trate entradas incompatíveis. Se preço ou quantidade forem negativos, lance uma

IllegalArgumentException. Com dados válidos, calcule o valor total do estoque. Utilize try-catch e

finally para exibir uma mensagem de encerramento.

Requisitos:

• O código deve compilar e executar em Java.

• Apresente mensagens claras para o usuário.

• Teste pelo menos um caso válido e um caso inválido. */