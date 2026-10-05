package exercicio4;

public class PagamentoBoleto implements Pagamento {

    @Override
    public void processarPagamento(double valor) {
        System.out.printf("[Boleto Bancário] Boleto no valor de R$ %.2f gerado. Aguardando compensação.%n", valor);
    }

    @Override
    public void cancelarPagamento() {
        System.out.println("[Boleto Bancário] Boleto cancelado junto à instituição financeira.");
    }
}
