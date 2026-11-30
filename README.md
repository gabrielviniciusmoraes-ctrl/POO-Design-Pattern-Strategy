# Sistema de Pagamento de Lanchonete — POO com Design Pattern Strategy

Atividade de Engenharia de Software: escolher um problema, apresentar a solução
usando Programação Orientada a Objetos e aplicar um Design Pattern.

**Problema escolhido:** cálculo do total de um pedido de lanchonete conforme a forma de pagamento.
**Design Pattern utilizado:** Strategy.
**Linguagem:** Java.

## 1. Problema

Uma lanchonete precisa calcular quanto cada cliente vai pagar, e o valor muda conforme a **forma de pagamento** escolhida.

As regras abaixo foram criadas para este exercício. O exemplo é um pedido de R$ 36,00:

| Forma de pagamento | Regra | Total do pedido |
| --- | --- | --- |
| Dinheiro | Paga o valor normal | R$ 36,00 |
| Pix | 5% de desconto | R$ 34,20 |
| Cartão de crédito | 3% de taxa da maquininha | R$ 37,08 |

**O que dá errado sem um padrão de projeto.** O jeito mais direto é um `if/else` dentro da classe `Pedido`:

```java
if (forma.equals("dinheiro")) {
    total = valor;
} else if (forma.equals("pix")) {
    total = valor - (valor * 0.05);
} else if (forma.equals("cartao")) {
    total = valor + (valor * 0.03);
}
```

Se a lanchonete passar a aceitar vale-refeição, será preciso mexer nesse `if`, que é código que já funcionava. Quanto mais formas de pagamento, maior e mais difícil de manter fica a classe `Pedido`.

## 2. Solução com POO

A solução divide o problema em classes pequenas, e cada classe tem uma tarefa:

| Classe | O que faz |
| --- | --- |
| `Produto` | Guarda o nome e o preço de um item |
| `Pedido` | Guarda o cliente, os produtos e a forma de pagamento; calcula o subtotal e o total |
| `FormaPagamento` | Interface: diz o que toda forma de pagamento precisa fazer |
| `PagamentoDinheiro`, `PagamentoPix`, `PagamentoCartao` | Cada uma calcula o total do seu jeito |
| `Main` | Monta um pedido e testa as três formas de pagamento |

**Conceitos de POO usados**

- **Classe e objeto:** `Produto` é a classe; `new Produto("X-Burger", 18.00)` cria um objeto dela.
- **Encapsulamento:** os atributos são `private` e só podem ser lidos pelos métodos `get`.
- **Interface e polimorfismo:** `FormaPagamento` tem três implementações. A chamada `calcularTotal(...)` faz uma conta diferente conforme o objeto.
- **Composição:** o `Pedido` tem uma lista de `Produto` e uma `FormaPagamento`.

## 3. Design Pattern: Strategy

O **Strategy** serve quando existem várias maneiras de fazer a mesma coisa (aqui, calcular o total). Cada maneira fica em uma classe própria, e dá para trocar de uma para outra sem mudar o resto do programa.

| Papel no padrão | Classe no projeto |
| --- | --- |
| Strategy (a interface) | `FormaPagamento` |
| Estratégias concretas | `PagamentoDinheiro`, `PagamentoPix`, `PagamentoCartao` |
| Contexto (quem usa a estratégia) | `Pedido` |

No código, o `Pedido` só chama o método da interface:

```java
public double calcularTotal() {
    return formaPagamento.calcularTotal(calcularSubtotal());
}
```

O `Pedido` não tem `if`. Ele pede o total à forma de pagamento que recebeu, e cada forma sabe fazer a sua conta.

**Vantagens**

- Para aceitar uma forma nova (por exemplo, vale-refeição) basta criar uma classe nova. O `Pedido` e as outras classes não mudam.
- A forma de pagamento pode ser trocada a qualquer momento com `setFormaPagamento(...)`.
- Cada regra fica em um lugar só, fácil de achar e de corrigir.

## 4. Diagrama de classes

![Diagrama de classes](docs/diagrama-classes.png)

Em cor, as classes que formam o padrão Strategy: o contexto (`Pedido`), a interface e as três estratégias concretas.

## 5. Arquivos do projeto

| Arquivo | O que é |
| --- | --- |
| `FormaPagamento.java` | Interface (o Strategy) |
| `PagamentoDinheiro.java`, `PagamentoPix.java`, `PagamentoCartao.java` | As formas de pagamento (estratégias concretas) |
| `Pedido.java` | Usa a forma de pagamento (contexto) |
| `Produto.java` | Um produto com nome e preço |
| `Main.java` | Programa principal |
| `docs/diagrama-classes.png` | Diagrama de classes |

## 6. Como executar

É preciso ter o Java (JDK) instalado. Dentro da pasta do projeto:

```bash
javac *.java
java Main
```

Saída do programa:

```text
Pedido de Maria
  - X-Burger: R$ 18,00
  - Refrigerante: R$ 6,00
  - Batata frita: R$ 12,00
Subtotal: R$ 36,00
Forma de pagamento: Dinheiro
Total a pagar: R$ 36,00

Pedido de Maria
  - X-Burger: R$ 18,00
  - Refrigerante: R$ 6,00
  - Batata frita: R$ 12,00
Subtotal: R$ 36,00
Forma de pagamento: Pix
Total a pagar: R$ 34,20

Pedido de Maria
  - X-Burger: R$ 18,00
  - Refrigerante: R$ 6,00
  - Batata frita: R$ 12,00
Subtotal: R$ 36,00
Forma de pagamento: Cartão de crédito
Total a pagar: R$ 37,08
```

Conferindo a conta à mão: R$ 36,00 − 5% = R$ 34,20 no Pix, e R$ 36,00 + 3% = R$ 37,08 no cartão. Em um computador configurado para o Brasil, o Java mostra vírgula nos decimais, como acima.

## 7. Conclusão

O Strategy tirou os `if` de dentro do `Pedido` e colocou cada regra de pagamento em uma classe própria. Para incluir uma forma nova, como o vale-refeição, basta criar uma classe que implemente `FormaPagamento` e acrescentá-la à lista do `Main`; o `Pedido` continua igual.

**Observação.** Neste exercício o dinheiro é guardado em `double` para manter o código simples. Em sistemas reais, o recomendado é usar `BigDecimal`.
