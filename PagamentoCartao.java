/**
 * Pagamento no cartão de crédito: a lanchonete cobra 3% de taxa da maquininha.
 */
public class PagamentoCartao implements FormaPagamento {

    private static final double TAXA = 0.03;

    @Override
    public String getNome() {
        return "Cartão de crédito";
    }

    @Override
    public double calcularTotal(double valor) {
        return valor + (valor * TAXA);
    }
}
