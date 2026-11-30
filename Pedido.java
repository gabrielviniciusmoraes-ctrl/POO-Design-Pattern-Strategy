import java.util.ArrayList;

/**
 * O pedido de um cliente.
 *
 * Repare que o Pedido não sabe calcular desconto nem taxa.
 * Quem faz esse cálculo é a forma de pagamento (Strategy).
 */
public class Pedido {

    private String cliente;
    private ArrayList<Produto> itens = new ArrayList<>();
    private FormaPagamento formaPagamento;

    public Pedido(String cliente, FormaPagamento formaPagamento) {
        this.cliente = cliente;
        this.formaPagamento = formaPagamento;
    }

    public void adicionarProduto(Produto produto) {
        itens.add(produto);
    }

    // Permite trocar a forma de pagamento a qualquer momento.
    public void setFormaPagamento(FormaPagamento formaPagamento) {
        this.formaPagamento = formaPagamento;
    }

    // Soma o preço de todos os produtos, sem desconto e sem taxa.
    public double calcularSubtotal() {
        double soma = 0;
        for (Produto produto : itens) {
            soma = soma + produto.getPreco();
        }
        return soma;
    }

    // Aqui o Strategy trabalha: o pedido só chama calcularTotal(),
    // sem saber se a forma de pagamento é dinheiro, Pix ou cartão.
    public double calcularTotal() {
        return formaPagamento.calcularTotal(calcularSubtotal());
    }

    public void mostrarResumo() {
        System.out.println("Pedido de " + cliente);
        for (Produto produto : itens) {
            System.out.printf("  - %s: R$ %.2f%n", produto.getNome(), produto.getPreco());
        }
        System.out.printf("Subtotal: R$ %.2f%n", calcularSubtotal());
        System.out.println("Forma de pagamento: " + formaPagamento.getNome());
        System.out.printf("Total a pagar: R$ %.2f%n", calcularTotal());
        System.out.println();
    }
}
