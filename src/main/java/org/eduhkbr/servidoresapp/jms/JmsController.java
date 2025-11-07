package org.eduhkbr.servidoresapp.jms;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/jms")
public class JmsController {

    private final IPedidoProducer pedidoProducer;

    @Autowired
    public JmsController(IPedidoProducer pedidoProducer) {
        this.pedidoProducer = pedidoProducer;
    }

    /**
     * GET /jms/info
     * Retorna informacoes sobre JMS
     */
    @GetMapping("/info")
    public Map<String, Object> info() {
        Map<String, Object> info = new HashMap<>();
        info.put("tecnologia", "JMS - Jakarta Messaging Service");
        info.put("provedor", "Apache Artemis Embedded");
        info.put("modelos", new String[]{"Point-to-Point (Queue)", "Publish-Subscribe (Topic)"});
        info.put("filas", new String[]{"pedido.queue"});
        info.put("topicos", new String[]{"pedido.topic"});
        info.put("status", "ATIVO");

        return info;
    }

    /**
     * POST /jms/enviar-fila
     * Envia mensagem para FILA (Point-to-Point)
     *
     * Body:
     * {
     *   "produtoId": 1,
     *   "nomeProduto": "Notebook",
     *   "quantidade": 2,
     *   "valorTotal": 5000.00
     * }
     */
    @PostMapping("/enviar-fila")
    public Map<String, Object> enviarParaFila(@RequestBody Map<String, Object> request) {
        System.out.println("\n[JMS Controller] Recebida requisicao para enviar mensagem");

        PedidoMensagem pedido = criarPedidoDaRequisicao(request);

        pedidoProducer.enviarPedidoParaFila(pedido);

        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("mensagem", "Pedido enviado para FILA com sucesso!");
        response.put("modelo", "Point-to-Point Queue");
        response.put("destino", "pedido.queue");
        response.put("pedido", pedido);
        response.put("info", "Verifique os logs para ver o consumer processar a mensagem!");

        return response;
    }

    /**
     * POST /jms/publicar-topico
     * Publica mensagem em TOPICO (Publish-Subscribe)
     *
     * Body: igual ao enviar-fila
     */
    @PostMapping("/publicar-topico")
    public Map<String, Object> publicarNoTopico(@RequestBody Map<String, Object> request) {
        System.out.println("\n[JMS Controller] Recebida requisicao para publicar no topico");

        PedidoMensagem pedido = criarPedidoDaRequisicao(request);

        pedidoProducer.publicarPedidoNoTopico(pedido);

        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("mensagem", "Pedido publicado em TOPICO com sucesso!");
        response.put("modelo", "Publish-Subscribe Topic");
        response.put("destino", "pedido.topic");
        response.put("pedido", pedido);
        response.put("info", "MULTIPLOS consumers receberao esta mensagem!");

        return response;
    }

    /**
     * POST /jms/enviar-texto
     * Envia mensagem de texto simples
     */
    @PostMapping("/enviar-texto")
    public Map<String, Object> enviarTexto(@RequestBody Map<String, String> request) {
        String texto = request.getOrDefault("texto", "Mensagem de teste");

        pedidoProducer.enviarMensagemTexto(texto);

        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("mensagem", "Texto enviado: " + texto);

        return response;
    }

    /**
     * GET /jms/exemplo
     * Envia um pedido de exemplo automaticamente
     */
    @GetMapping("/exemplo")
    public Map<String, Object> enviarExemplo() {
        System.out.println("\n[JMS Controller] Enviando pedido de EXEMPLO");

        PedidoMensagem pedido = new PedidoMensagem(
            System.currentTimeMillis(),
            1L,
            "Notebook Dell XPS",
            2,
            5000.00
        );

        pedidoProducer.enviarPedidoParaFila(pedido);

        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("mensagem", "Pedido de exemplo enviado!");
        response.put("pedido", pedido);
        response.put("dica", "Verifique os logs do console para ver o consumer processar!");

        return response;
    }

    /**
     * Helper para criar PedidoMensagem do request
     */
    private PedidoMensagem criarPedidoDaRequisicao(Map<String, Object> request) {
        Long pedidoId = System.currentTimeMillis();
        Long produtoId = getLongValue(request, "produtoId", 1L);
        String nomeProduto = (String) request.getOrDefault("nomeProduto", "Produto Teste");
        Integer quantidade = getIntValue(request, "quantidade", 1);
        Double valorTotal = getDoubleValue(request, "valorTotal", 100.0);

        return new PedidoMensagem(pedidoId, produtoId, nomeProduto, quantidade, valorTotal);
    }

    private Long getLongValue(Map<String, Object> map, String key, Long defaultValue) {
        Object value = map.get(key);
        if (value instanceof Number) {
            return ((Number) value).longValue();
        }
        return defaultValue;
    }

    private Integer getIntValue(Map<String, Object> map, String key, Integer defaultValue) {
        Object value = map.get(key);
        if (value instanceof Number) {
            return ((Number) value).intValue();
        }
        return defaultValue;
    }

    private Double getDoubleValue(Map<String, Object> map, String key, Double defaultValue) {
        Object value = map.get(key);
        if (value instanceof Number) {
            return ((Number) value).doubleValue();
        }
        return defaultValue;
    }
}

