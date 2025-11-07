package org.eduhkbr.servidoresapp.jms;

public interface IPedidoProducer {
    void enviarPedidoParaFila(PedidoMensagem pedido);
    void publicarPedidoNoTopico(PedidoMensagem pedido);
    void enviarMensagemTexto(String mensagem);
}

