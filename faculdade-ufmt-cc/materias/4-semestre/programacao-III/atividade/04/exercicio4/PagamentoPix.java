package exercicio4;

public class PagamentoPix implements Pagamento {

    @Override
    public void processarPagamento(double valor) {
        System.out.printf("[PIX] Transferência instantânea de R$ %.2f concluída com sucesso.%n", valor);
    }

    @Override
    public void cancelarPagamento() {
        System.out.println("[PIX] Devolução instantânea realizada para a conta de origem.");
    }
}
