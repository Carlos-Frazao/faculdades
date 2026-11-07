import java.util.Scanner;

public class ConversaoTexto {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        
        System.out.print("Digita um número (vou ler como texto e tentar converter): ");
        String texto = scan.nextLine();
        
        try {
            int numero = Integer.parseInt(texto); // Onde a mágica (ou o erro) acontece
            System.out.println("Sucesso! O número convertido foi: " + numero);
        } catch (NumberFormatException e) {
            System.out.println("Erro: '" + texto + "' não é um número inteiro válido, cara. Nada de letras ou decimais com ponto.");
        } finally {
            System.out.println("Encerrando programa..."); // Isso aqui executa independentemente do que rolou em cima
            scan.close();
        }
    }
}

/* 2. Conversão de Texto para Número

Solicite ao usuário um valor inteiro como texto (String) e converta-o para int. Utilize try-catch para
tratar NumberFormatException quando o texto não representar um inteiro válido. Inclua um bloco

finally que sempre exiba “Encerrando programa...”. Teste com número válido, letras e número decimal.

Requisitos:

• O código deve compilar e executar em Java.

• Apresente mensagens claras para o usuário.

• Teste pelo menos um caso válido e um caso inválido. */