/**
 * Um produto vendido na lanchonete.
 *
 * Os atributos são privados (encapsulamento): só é possível lê-los
 * pelos métodos get, e o valor é definido uma única vez, no construtor.
 */
public class Produto {

    private String nome;
    private double preco;

    public Produto(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }
}
