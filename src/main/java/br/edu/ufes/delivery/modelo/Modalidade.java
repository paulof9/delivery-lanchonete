package br.edu.ufes.delivery.modelo;

// como o cliente recebe o pedido.
// a modalidade decide qual rota o pedido percorre:
// entrega passa pelo filtro de frete, retirada pula o frete.
public enum Modalidade {
    ENTREGA,
    RETIRADA
}
