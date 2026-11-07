public class ExcecaoPropagada {

    // 'throws' avisa na assinatura que a exceção vai ser jogada para quem chamou
    public static void validarIdade(int idade) throws IllegalArgumentException {
        if (idade < 0) {
            // 'throw' é o gatilho que lança o erro de fato
            throw new IllegalArgumentException("Idade não pode ser negativa.");
        }
        System.out.println("Idade válida: " + idade);
    }

    public static void main(String[] args) {
        try {
            System.out.println("Testando idade válida (21):");
            validarIdade(21); // Vai dar bom
            
            System.out.println("\nTestando idade inválida (-5):");
            validarIdade(-5); // Vai dar ruim e pular pro catch
        } catch (IllegalArgumentException e) {
            System.out.println("Erro capturado no main: " + e.getMessage());
        }
    }
}

/* 5. Método com Exceção Propagada
Crie um método validarIdade(int idade) que lance uma exceção quando a idade for negativa. Utilize

throw para lançar a exceção e declare-a com throws quando aplicável. Invoque o método a partir de
outro método e trate a exceção com try-catch. Comente no código a diferença entre throw e throws.

Requisitos:

• O código deve compilar e executar em Java.

• Apresente mensagens claras para o usuário.

• Teste pelo menos um caso válido e um caso inválido. */