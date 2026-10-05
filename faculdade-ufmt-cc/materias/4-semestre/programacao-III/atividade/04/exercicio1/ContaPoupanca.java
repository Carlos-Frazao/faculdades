package exercicio1;

public class ContaPoupanca extends ContaBancaria {

    public ContaPoupanca(String titular, double saldoInicial) {
        super(titular, saldoInicial);
    }

    @Override
    public void sacar(double valor) {
        if (valor <= 0) {
            System.out.println("[Conta Poupança - " + titular + "] Erro: Valor de saque deve ser positivo.");
        } else if (saldo >= valor) {
            saldo -= valor;
            System.out.printf("[Conta Poupança - %s] Saque de R$ %.2f realizado (Sem taxa). Novo saldo: R$ %.2f%n",
                    titular, valor, saldo);
        } else {
            System.out.printf("[Conta Poupança - %s] Saque de R$ %.2f negado! Saldo insuficiente (Disponível: R$ %.2f).%n",
                    titular, valor, saldo);
        }
    }

    @Override
    public void depositar(double valor) {
        if (valor > 0) {
            saldo += valor;
            System.out.printf("[Conta Poupança - %s] Depósito de R$ %.2f realizado. Novo saldo: R$ %.2f%n",
                    titular, valor, saldo);
        } else {
            System.out.println("[Conta Poupança - " + titular + "] Erro: Valor de depósito inválido.");
        }
    }
}
