package Exercicio5DeliveryRestaurante.application;

public class SistemaDelivery {
    public static void main(String[] args) {
        Cliente cliente = new Cliente("João", "joao@email.com", "123");

        if (!cliente.autenticar("joao@email.com", "123")) {
            System.out.println("Usuário ou senha inválidos.");
            return;
        }

        Pedido pedido = new Pedido();
        pedido.adicionarProduto(new Produto("Pizza", 35));
        pedido.adicionarProduto(new Produto("Refrigerante", 10));

        System.out.println("Total: R$ " + pedido.calcularTotal());

        Pagamento pagamento = new Pagamento(FormaPagamento.PIX);

        if (!pagamento.validarPagamento()) {
            System.out.println("Pagamento não autorizado.");
        } else {
            pedido.gerarNumeroPedido(1001);
            System.out.println("Pedido realizado com sucesso.");
        }
    }
}