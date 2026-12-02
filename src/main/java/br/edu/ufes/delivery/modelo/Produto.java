package br.edu.ufes.delivery.modelo;

import java.math.BigDecimal;

// cardápio da lanchonete: lista fixa de produtos, cada um com nome e preço.
public enum Produto {
    HAMBURGUER("Hambúrguer da casa", "25.00"),
    SANDUICHE("Sanduíche vegetariano", "22.00"),
    BATATA("Batata frita", "12.00"),
    SUCO("Suco natural", "8.00");

    private final String nome;
    private final BigDecimal preco;

    // o preço vem como texto e vira bigdecimal, para não ter erro de arredondamento
    // (double erra contas de dinheiro, bigdecimal não).
    Produto(String nome, String preco) {
        this.nome = nome;
        this.preco = new BigDecimal(preco);
    }

    // nome para exibir
    public String getNome() {
        return nome;
    }

    // preço unitário
    public BigDecimal getPreco() {
        return preco;
    }
}
