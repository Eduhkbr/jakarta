package org.eduhkbr.servidoresapp.jms;

import org.springframework.jms.core.JmsTemplate;
import org.springframework.stereotype.Component;

/**
 * EXEMPLO DE JMS PRODUCER (Produtor de Mensagens)
 *
 * Demonstra: Envio de mensagens assincronas via JMS
 * Modelos: Point-to-Point (Queue) e Publish-Subscribe (Topic)
 */
@Component
public class PedidoProducer implements IPedidoProducer {

    private final JmsTemplate jmsTemplate;

    private static final String PEDIDO_QUEUE = "pedido.queue";
    private static final String PEDIDO_TOPIC = "pedido.topic";

    public PedidoProducer(JmsTemplate jmsTemplate) {
        this.jmsTemplate = jmsTemplate;
    }

    /**
     * Envia mensagem para FILA (Point-to-Point)
     * Um unico consumidor processa a mensagem
     */
    public void enviarPedidoParaFila(PedidoMensagem pedido) {
        System.out.println("[JMS Producer] Enviando pedido para FILA: " + pedido);

        try {
            jmsTemplate.convertAndSend(PEDIDO_QUEUE, pedido);
            System.out.println("[JMS Producer] Pedido enviado com sucesso!");
        } catch (Exception e) {
            System.err.println("[JMS Producer] Erro: " + e.getMessage());
            throw new RuntimeException("Falha ao enviar mensagem JMS", e);
        }
    }

    /**
     * Publica mensagem em TOPICO (Publish-Subscribe)
     * Multiplos assinantes recebem a mensagem
     */
    public void publicarPedidoNoTopico(PedidoMensagem pedido) {
        System.out.println("[JMS Producer] Publicando pedido no TOPICO: " + pedido);

        try {
            jmsTemplate.convertAndSend(PEDIDO_TOPIC, pedido);
            System.out.println("[JMS Producer] Pedido publicado!");
        } catch (Exception e) {
            System.err.println("[JMS Producer] Erro: " + e.getMessage());
        }
    }

    /**
     * Envia mensagem de texto simples
     */
    public void enviarMensagemTexto(String mensagem) {
        System.out.println("[JMS Producer] Enviando texto: " + mensagem);
        jmsTemplate.convertAndSend(PEDIDO_QUEUE, mensagem);
    }
}

