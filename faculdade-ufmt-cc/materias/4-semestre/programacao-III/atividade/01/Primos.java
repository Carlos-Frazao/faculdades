/*Números Primos 
Número primo é aquele que só é divisível por ele mesmo e pela unidade. Fazer um 
algoritmo que determine e escreva os números primos compreendidos entre um intervalo 
fornecido pelo usuário
 */
public class Primos {
    public static void main(String[] args) {
        int inicio = 10; // Valor inicial do intervalo
        int fim = 50; // Valor final do intervalo

        System.out.println("Números primos entre " + inicio + " e " + fim + ":");
        for (int i = inicio; i <= fim; i++) {
            if (isPrimo(i)) {
                System.out.print(i + " ");
            }
        }
    }

    // Função para verificar se um número é primo
    public static boolean isPrimo(int numero) {
        if (numero <= 1) {
            return false;
        }
        for (int i = 2; i <= Math.sqrt(numero); i++) {
            if (numero % i == 0) {
                return false;
            }
        }
        return true;
    }

}
