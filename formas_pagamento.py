from abc import ABC, abstractmethod


class FormaPagamento(ABC):
    """Interface do Strategy.

    Toda forma de pagamento precisa ter estes dois métodos.
    """

    @abstractmethod
    def get_nome(self):
        pass

    @abstractmethod
    def calcular_total(self, valor):
        pass


class PagamentoDinheiro(FormaPagamento):
    """Dinheiro: paga o valor normal."""

    def get_nome(self):
        return "Dinheiro"

    def calcular_total(self, valor):
        return valor


class PagamentoPix(FormaPagamento):
    """Pix: 5% de desconto."""

    DESCONTO = 0.05

    def get_nome(self):
        return "Pix"

    def calcular_total(self, valor):
        return valor - (valor * self.DESCONTO)


class PagamentoCartao(FormaPagamento):
    """Cartão de crédito: 3% de taxa da maquininha."""

    TAXA = 0.03

    def get_nome(self):
        return "Cartão de crédito"

    def calcular_total(self, valor):
        return valor + (valor * self.TAXA)
