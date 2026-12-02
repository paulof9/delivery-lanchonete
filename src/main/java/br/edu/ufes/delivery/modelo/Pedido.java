package br.edu.ufes.delivery.modelo;

import java.math.BigDecimal;
import java.util.List;

// o pedido é a mensagem que passa pelos canais do pipeline.
// é um record, então é imutável: nenhum filtro altera o pedido que recebeu.
public record Pedido(
        List<Item> itens,          // produtos e quantidades escolhidos
        Modalidade modalidade,     // entrega ou retirada
        BigDecimal distanciaKm,    // usada só na entrega, para o frete
        String cupom,              // código digitado pelo cliente (ou null)
        BigDecimal subtotal,       // preenchido pelo filtro calcularsubtotal
        BigDecimal desconto,       // preenchido pelo filtro aplicarcupom
        BigDecimal frete,          // preenchido pelo filtro calcularfrete
        BigDecimal total,          // preenchido pelo filtro totalizarpedido
        String erro) {             // preenchido pela validação se o pedido for inválido

    // valor zero com duas casas decimais, usado como desconto e frete iniciais
    private static final BigDecimal ZERO = new BigDecimal("0.00");

    // cria o pedido como entra no pipeline: só os dados do cliente, nada calculado ainda.
    public static Pedido novo(List<Item> itens, Modalidade modalidade, BigDecimal distanciaKm, String cupom) {
        String codigo = null;
        if (cupom != null && !cupom.isBlank()) {
            codigo = cupom.trim().toUpperCase();
        }
        return new Pedido(List.copyOf(itens), modalidade, distanciaKm, codigo, null, ZERO, ZERO, null, null);
    }

    // métodos "com...": cada um devolve um pedido novo, igual ao atual, trocando só um campo.

    // usado pela validação
    public Pedido comErro(String mensagem) {
        return new Pedido(itens, modalidade, distanciaKm, cupom, subtotal, desconto, frete, total, mensagem);
    }

    // usado pelo calcularsubtotal
    public Pedido comSubtotal(BigDecimal valor) {
        return new Pedido(itens, modalidade, distanciaKm, cupom, valor, desconto, frete, total, erro);
    }

    // usado pelo aplicarcupom
    public Pedido comDesconto(BigDecimal valor) {
        return new Pedido(itens, modalidade, distanciaKm, cupom, subtotal, valor, frete, total, erro);
    }

    // usado pelo calcularfrete
    public Pedido comFrete(BigDecimal valor) {
        return new Pedido(itens, modalidade, distanciaKm, cupom, subtotal, desconto, valor, total, erro);
    }

    // usado pelo totalizarpedido
    public Pedido comTotal(BigDecimal valor) {
        return new Pedido(itens, modalidade, distanciaKm, cupom, subtotal, desconto, frete, valor, erro);
    }

    // o pedido é válido quando não tem erro.
    // é o que o message filter (pedidovalido) consulta para deixar seguir ou barrar.
    public boolean valido() {
        return erro == null;
    }

    // texto mostrado no log a cada filtro: se rejeitado, mostra o motivo;
    // se não, mostra subtotal, desconto, frete e total.
    @Override
    public String toString() {
        if (!valido()) {
            return "Pedido REJEITADO: " + erro;
        }
        return "Pedido " + modalidade
                + " | subtotal=" + texto(subtotal)
                + " | desconto=" + texto(desconto)
                + " | frete=" + texto(frete)
                + " | total=" + texto(total);
    }

    // formata o valor como "R$ 25,00", ou "?" se ainda não foi calculado
    private static String texto(BigDecimal valor) {
        return valor == null ? "?" : "R$ " + valor.toPlainString().replace('.', ',');
    }
}
