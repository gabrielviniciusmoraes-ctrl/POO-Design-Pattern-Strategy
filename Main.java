public class Main {

    public static void main(String[] args) {
        // Cria o pedido e adiciona os produtos.
        Pedido pedido = new Pedido("Maria", new PagamentoDinheiro());
        pedido.adicionarProduto(new Produto("X-Burger", 18.00));
        pedido.adicionarProduto(new Produto("Refrigerante", 6.00));
        pedido.adicionarProduto(new Produto("Batata frita", 12.00));

        // As três formas de pagamento são tratadas como FormaPagamento (polimorfismo).
        FormaPagamento[] formas = {
            new PagamentoDinheiro(),
            new PagamentoPix(),
            new PagamentoCartao()
        };

        // Mostra o mesmo pedido com cada forma de pagamento.
        for (FormaPagamento forma : formas) {
            pedido.setFormaPagamento(forma); // troca a estratégia
            pedido.mostrarResumo();
        }
    }
}
