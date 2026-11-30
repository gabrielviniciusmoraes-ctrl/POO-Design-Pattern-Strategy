class Produto:
    """Um produto da lanchonete, com nome e preço."""

    def __init__(self, nome, preco):
        # O "_" no começo do nome indica que o atributo é privado (encapsulamento).
        self._nome = nome
        self._preco = preco

    def get_nome(self):
        return self._nome

    def get_preco(self):
        return self._preco
