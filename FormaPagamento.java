/**
 * Interface do padrão Strategy.
 *
 * Toda forma de pagamento precisa ter um nome e saber calcular
 * quanto o cliente vai pagar a partir do valor dos produtos.
 */
public interface FormaPagamento {

    String getNome();

    double calcularTotal(double valor);
}
