public class Fibonacci {
    public static void main (String[] args) {
        System.out.println("Saída de dados, e testando o ambiente");

        // Quantidade de elementos
        int limite = 30;

        // Elemento
        int elemento = 1;
        
        // Os dois primeiros elementos da série valem 1
        int atual = 1;
        int anterior = 0; 
        
        System.out.println("Os " + limite + " primeiros elementos da série de Fibonacci:");
        
        for (int i = 1; i <= limite; i++) {
            // Laço elemento 
            int x = elemento++;
            System.out.print(x + "° Elemento --> " + atual + " \n");
            
            // Calcula o próximo elemento somando os dois anteriores
            int proximo = atual + anterior;

            // Atualiza os valores para a próxima iteração do loop
            anterior = atual;
            atual = proximo;
        }
    }
}