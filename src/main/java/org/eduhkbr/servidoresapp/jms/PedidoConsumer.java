package org.eduhkbr.servidoresapp.jms;

import org.springframework.jms.annotation.JmsListener;
import org.springframework.stereotype.Component;

/**
 * EXEMPLO DE JMS CONSUMER (Consumidor de Mensagens)
 *
 * Demonstra: Recebimento assincrono de mensagens JMS
 * Pattern: Message-Driven Bean (MDB)
 */
@Component
public class PedidoConsumer {

    /**
     * Consome mensagens da FILA
     * Executado automaticamente quando mensagem chega
     */
    @JmsListener(destination = "pedido.queue")
    public void receberPedidoDaFila(PedidoMensagem pedido) {
        System.out.println("[JMS Consumer] ======================================");
        System.out.println("[JMS Consumer] NOVA MENSAGEM RECEBIDA DA FILA!");
        System.out.println("[JMS Consumer] Pedido: " + pedido);
        System.out.println("[JMS Consumer] ======================================");

        try {
            processarPedido(pedido);
            System.out.println("[JMS Consumer] Pedido processado com sucesso!");
        } catch (Exception e) {
            System.err.println("[JMS Consumer] Erro: " + e.getMessage());
            throw new RuntimeException("Falha no processamento", e);
        }
    }

    /**
     * Consome mensagens do TOPICO
     * Multiplos consumers podem escutar o mesmo topico
     */
    @JmsListener(destination = "pedido.topic")
    public void receberPedidoDoTopico(PedidoMensagem pedido) {
        System.out.println("[JMS Consumer TOPIC] Evento recebido: " + pedido);
        notificarCliente(pedido);
    }

    /**
     * Segundo consumer do TOPICO - demonstra Publish-Subscribe
     */
    @JmsListener(destination = "pedido.topic")
    public void atualizarEstoque(PedidoMensagem pedido) {
        System.out.println("[JMS Consumer ESTOQUE] Atualizando estoque para pedido: " + pedido.getPedidoId());
        System.out.println("[JMS Consumer ESTOQUE] Removendo " + pedido.getQuantidade() +
            " unidades do produto " + pedido.getNomeProduto());
    }

    private void processarPedido(PedidoMensagem pedido) {
        System.out.println("[JMS Consumer] Processando pedido ID: " + pedido.getPedidoId());
        System.out.println("[JMS Consumer] Produto: " + pedido.getNomeProduto());
        System.out.println("[JMS Consumer] Quantidade: " + pedido.getQuantidade());
        System.out.println("[JMS Consumer] Valor: R$ " + pedido.getValorTotal());

        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    private void notificarCliente(PedidoMensagem pedido) {
        System.out.println("[JMS Consumer TOPIC] Enviando email para pedido: " + pedido.getPedidoId());
    }
}

