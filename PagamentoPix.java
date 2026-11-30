/**
 * Pagamento por Pix: a lanchonete dá 5% de desconto.
 */
public class PagamentoPix implements FormaPagamento {

    private static final double DESCONTO = 0.05;

    @Override
    public String getNome() {
        return "Pix";
    }

    @Override
    public double calcularTotal(double valor) {
        return valor - (valor * DESCONTO);
    }
}
