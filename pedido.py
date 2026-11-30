def formatar_real(valor):
    """Mostra o valor no formato brasileiro. Exemplo: 36.0 vira 'R$ 36,00'."""
    return "R$ " + f"{valor:.2f}".replace(".", ",")


class Pedido:
    """O pedido de um cliente.

    Repare que o Pedido não sabe calcular desconto nem taxa.
    Quem faz esse cálculo é a forma de pagamento (Strategy).
    """

    def __init__(self, cliente, forma_pagamento):
        self._cliente = cliente
        self._itens = []
        self._forma_pagamento = forma_pagamento

    def adicionar_produto(self, produto):
        self._itens.append(produto)

    # Permite trocar a forma de pagamento a qualquer momento.
    def set_forma_pagamento(self, forma_pagamento):
        self._forma_pagamento = forma_pagamento

    # Soma o preço de todos os produtos, sem desconto e sem taxa.
    def calcular_subtotal(self):
        soma = 0
        for produto in self._itens:
            soma = soma + produto.get_preco()
        return soma

    # Aqui o Strategy trabalha: o pedido só chama calcular_total(),
    # sem saber se a forma de pagamento é dinheiro, Pix ou cartão.
    def calcular_total(self):
        return self._forma_pagamento.calcular_total(self.calcular_subtotal())

    def mostrar_resumo(self):
        print(f"Pedido de {self._cliente}")
        for produto in self._itens:
            print(f"  - {produto.get_nome()}: {formatar_real(produto.get_preco())}")
        print(f"Subtotal: {formatar_real(self.calcular_subtotal())}")
        print(f"Forma de pagamento: {self._forma_pagamento.get_nome()}")
        print(f"Total a pagar: {formatar_real(self.calcular_total())}")
        print()
