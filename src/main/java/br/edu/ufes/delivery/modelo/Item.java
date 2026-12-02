package br.edu.ufes.delivery.modelo;

import java.math.BigDecimal;

// uma linha do pedido: qual produto e quantas unidades.
// também é record, então é imutável.
public record Item(Produto produto, int quantidade) {

    // valor da linha = preço do produto × quantidade (ex.: 2 × r$ 25,00 = r$ 50,00).
    public BigDecimal valor() {
        return produto.getPreco().multiply(BigDecimal.valueOf(quantidade));
    }
}
