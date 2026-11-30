from produto import Produto
from pedido import Pedido
from formas_pagamento import PagamentoDinheiro, PagamentoPix, PagamentoCartao

# Cria o pedido e adiciona os produtos.
pedido = Pedido("Maria", PagamentoDinheiro())
pedido.adicionar_produto(Produto("X-Burger", 18.00))
pedido.adicionar_produto(Produto("Refrigerante", 6.00))
pedido.adicionar_produto(Produto("Batata frita", 12.00))

# As três formas de pagamento são tratadas como FormaPagamento (polimorfismo).
formas = [PagamentoDinheiro(), PagamentoPix(), PagamentoCartao()]

# Mostra o mesmo pedido com cada forma de pagamento.
for forma in formas:
    pedido.set_forma_pagamento(forma)  # troca a estratégia
    pedido.mostrar_resumo()
