package exercicio1;

public class ContaCorrente extends ContaBancaria {
    private static final double TAXA_SAQUE = 1.00;

    public ContaCorrente(String titular, double saldoInicial) {
        super(titular, saldoInicial);
    }

    @Override
    public void sacar(double valor) {
        double custoTotal = valor + TAXA_SAQUE;
        if (valor <= 0) {
            System.out.println("[Conta Corrente - " + titular + "] Erro: Valor de saque deve ser positivo.");
        } else if (saldo >= custoTotal) {
            saldo -= custoTotal;
            System.out.printf("[Conta Corrente - %s] Saque de R$ %.2f realizado (Taxa: R$ %.2f). Novo saldo: R$ %.2f%n",
                    titular, valor, TAXA_SAQUE, saldo);
        } else {
            System.out.printf("[Conta Corrente - %s] Saque de R$ %.2f negado! Saldo insuficiente (Necessário R$ %.2f com taxa, disponível R$ %.2f).%n",
                    titular, valor, custoTotal, saldo);
        }
    }

    @Override
    public void depositar(double valor) {
        if (valor > 0) {
            saldo += valor;
            System.out.printf("[Conta Corrente - %s] Depósito de R$ %.2f realizado. Novo saldo: R$ %.2f%n",
                    titular, valor, saldo);
        } else {
            System.out.println("[Conta Corrente - " + titular + "] Erro: Valor de depósito inválido.");
        }
    }
}
