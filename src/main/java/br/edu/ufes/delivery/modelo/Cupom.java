package br.edu.ufes.delivery.modelo;

import java.math.BigDecimal;

// cupons aceitos pela lanchonete. o desconto é um percentual sobre o subtotal dos produtos
// (não sobre o frete).
public enum Cupom {
    BEMVINDO10("10"),   // 10% de desconto
    LANCHE20("20");     // 20% de desconto

    private final BigDecimal percentual;

    Cupom(String percentual) {
        this.percentual = new BigDecimal(percentual);
    }

    // usado pelo filtro aplicarcupom para calcular o desconto
    public BigDecimal getPercentual() {
        return percentual;
    }

    // diz se existe um cupom com esse código.
    // usado pela validação: cupom que não existe (ex.: "GRATIS") rejeita o pedido.
    public static boolean existe(String codigo) {
        for (Cupom cupom : values()) {
            if (cupom.name().equals(codigo)) {
                return true;
            }
        }
        return false;
    }
}
