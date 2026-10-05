package exercicio2;

public abstract class Funcionario {
    protected String nome;
    protected String matricula;
    protected double salarioBase;

    public Funcionario(String nome, String matricula, double salarioBase) {
        this.nome = nome;
        this.matricula = matricula;
        this.salarioBase = salarioBase;
    }

    public abstract double calcularSalario();

    public String getNome() {
        return nome;
    }

    public String getMatricula() {
        return matricula;
    }

    public double getSalarioBase() {
        return salarioBase;
    }

    public void exibirDados() {
        System.out.printf("Funcionário: %s | Matrícula: %s | Salário-Base: R$ %.2f | Salário Final: R$ %.2f%n",
                nome, matricula, salarioBase, calcularSalario());
    }
}
