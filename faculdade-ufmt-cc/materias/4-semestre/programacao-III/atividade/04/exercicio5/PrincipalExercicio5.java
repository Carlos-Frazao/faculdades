package exercicio5;

public class PrincipalExercicio5 {
    public static void main(String[] args) {
        System.out.println("=== EXERCÍCIO 5: ENUMERAÇÃO PARA STATUS DE PEDIDO ===");

        Pedido p1 = new Pedido(101, 159.90);
        Pedido p2 = new Pedido(102, 349.00);
        Pedido p3 = new Pedido(103, 75.50);

        // Alterando os estados para testar diferentes situações
        p2.alterarStatus(StatusPedido.PAGO);
        p2.alterarStatus(StatusPedido.ENVIADO);

        p3.alterarStatus(StatusPedido.CANCELADO);

        Pedido[] pedidos = {p1, p2, p3};

        for (Pedido p : pedidos) {
            p.exibirMensagemStatus();
        }

        System.out.println("-----------------------------------------------------");
        p1.alterarStatus(StatusPedido.ENTREGUE);
        p1.exibirMensagemStatus();
    }
}
