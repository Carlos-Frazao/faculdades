package exercicio4;

public class PagamentoCartao implements Pagamento {

    @Override
    public void processarPagamento(double valor) {
        System.out.printf("[Cartão de Crédito] Pagamento de R$ %.2f aprovado pela operadora.%n", valor);
    }

    @Override
    public void cancelarPagamento() {
        System.out.println("[Cartão de Crédito] Pagamento estornado na fatura do cliente.");
    }
}
