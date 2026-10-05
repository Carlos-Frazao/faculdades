package exercicio2;

public class PrincipalExercicio2 {
    public static void main(String[] args) {
        System.out.println("=== EXERCÍCIO 2: SISTEMA DE FUNCIONÁRIOS ===");

        // Utilizando referências do tipo abstrato Funcionario
        Funcionario func1 = new FuncionarioCLT("Marcos Oliveira", "CLT-001", 3000.00);
        Funcionario func2 = new FuncionarioComissionado("Fernanda Lima", "COM-002", 2200.00, 850.00);

        func1.exibirDados();
        func2.exibirDados();
    }
}
