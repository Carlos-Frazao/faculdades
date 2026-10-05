package exercicio4;

public class PrincipalExercicio4 {
    public static void main(String[] args) {
        System.out.println("=== EXERCÍCIO 4: SISTEMA DE PAGAMENTOS ===");

        Pagamento[] pagamentos = {
            new PagamentoCartao(),
            new PagamentoPix(),
            new PagamentoBoleto()
        };

        double[] valores = {250.00, 89.90, 420.50};

        for (int i = 0; i < pagamentos.length; i++) {
            pagamentos[i].processarPagamento(valores[i]);
            pagamentos[i].cancelarPagamento();
            System.out.println("------------------------------------------");
        }
    }
}
