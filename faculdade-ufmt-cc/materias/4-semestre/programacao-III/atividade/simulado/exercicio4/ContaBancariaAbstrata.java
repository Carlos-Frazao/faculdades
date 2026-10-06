package exercicio4;

// Classe abstrata ContaBancariaAbstrata
public abstract class ContaBancariaAbstrata {
    protected double saldo;

    public abstract boolean sacar(double valor);
    public abstract void depositar(double valor);
}