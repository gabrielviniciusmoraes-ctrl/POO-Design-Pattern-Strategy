/**
 * Pagamento em dinheiro: o cliente paga o valor normal,
 * sem desconto e sem taxa.
 */
public class PagamentoDinheiro implements FormaPagamento {

    @Override
    public String getNome() {
        return "Dinheiro";
    }

    @Override
    public double calcularTotal(double valor) {
        return valor;
    }
}
