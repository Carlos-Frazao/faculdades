import java.util.Scanner;

public class AcessoVetor {
    public static void main(String[] args) {
        String[] nomes = {"Elliot", "Darlene", "Angela", "Tyrell", "Mr. Robot"}; // Vetor tamanho 5
        Scanner scan = new Scanner(System.in);
        
        System.out.print("Qual índice do vetor você quer acessar? (0 a 4): ");
        int indice = scan.nextInt();
        
        try {
            System.out.println("O nome na posição " + indice + " é: " + nomes[indice]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Erro: Você viajou no índice. O vetor só vai de 0 a 4. Posição " + indice + " não existe.");
        } finally {
            scan.close();
        }
    }
}

/* 4. Acesso a Posições de um Vetor

Crie um vetor de cinco nomes e solicite um índice para consultar um nome. Utilize try-catch para tratar
o acesso a uma posição inexistente, incluindo índices negativos e maiores ou iguais ao tamanho do
vetor. Apresente uma mensagem adequada sem encerrar inesperadamente. Teste diferentes índices.

Requisitos:

• O código deve compilar e executar em Java.

• Apresente mensagens claras para o usuário.

• Teste pelo menos um caso válido e um caso inválido. */