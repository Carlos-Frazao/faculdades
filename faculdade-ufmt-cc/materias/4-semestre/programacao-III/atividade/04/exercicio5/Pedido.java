package exercicio5;

public class Pedido {
    private int numero;
    private double valor;
    private StatusPedido status;

    public Pedido(int numero, double valor) {
        this.numero = numero;
        this.valor = valor;
        this.status = StatusPedido.AGUARDANDO_PAGAMENTO;
    }

    public void alterarStatus(StatusPedido novoStatus) {
        this.status = novoStatus;
    }

    public int getNumero() {
        return numero;
    }

    public double getValor() {
        return valor;
    }

    public StatusPedido getStatus() {
        return status;
    }

    public void exibirMensagemStatus() {
        System.out.printf("Pedido #%d (R$ %.2f) - Status [%s]: ", numero, valor, status);
        switch (status) {
            case AGUARDANDO_PAGAMENTO:
                System.out.println("Aguardando a confirmação do pagamento pelo cliente.");
                break;
            case PAGO:
                System.out.println("Pagamento confirmado! O pedido está sendo preparado.");
                break;
            case ENVIADO:
                System.out.println("O pedido foi despachado e está a caminho do destinatário.");
                break;
            case ENTREGUE:
                System.out.println("O pedido foi entregue ao cliente com sucesso!");
                break;
            case CANCELADO:
                System.out.println("O pedido foi cancelado.");
                break;
        }
    }
}
