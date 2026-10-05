package exercicio2;

public class FuncionarioCLT extends Funcionario {
    private static final double ADICIONAL_CLT = 0.10; // 10%

    public FuncionarioCLT(String nome, String matricula, double salarioBase) {
        super(nome, matricula, salarioBase);
    }

    @Override
    public double calcularSalario() {
        return salarioBase + (salarioBase * ADICIONAL_CLT);
    }
}
