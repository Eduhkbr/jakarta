package org.eduhkbr.servidoresapp.web;

import org.eduhkbr.servidoresapp.jms.PedidoMensagem;
import org.eduhkbr.servidoresapp.jms.IPedidoProducer;
import org.eduhkbr.servidoresapp.jta.ITransacaoDistribuidaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/integration")
public class IntegrationController {

    private final IPedidoProducer pedidoProducer;
    private final ITransacaoDistribuidaService transacaoService;

    @Autowired
    public IntegrationController(IPedidoProducer pedidoProducer, ITransacaoDistribuidaService transacaoService) {
        this.pedidoProducer = pedidoProducer;
        this.transacaoService = transacaoService;
    }

    @GetMapping("/jms")
    public String jmsPage(Model model) {
        if (!model.containsAttribute("result")) {
            model.addAttribute("result", "");
        }
        return "jms";
    }

    @PostMapping("/jms/send")
    public String sendJms(@RequestParam(required = false) Long produtoId,
                          @RequestParam String nomeProduto,
                          @RequestParam Integer quantidade,
                          @RequestParam Double valorTotal,
                          Model model) {
        try {
            Long id = (produtoId != null) ? produtoId : System.currentTimeMillis();
            PedidoMensagem pedido = new PedidoMensagem(id, 1L, nomeProduto, quantidade, valorTotal);
            pedidoProducer.enviarPedidoParaFila(pedido);
            model.addAttribute("result", "Mensagem JMS enviada com sucesso! PedidoId=" + id);
        } catch (Exception e) {
            model.addAttribute("result", "Erro ao enviar mensagem JMS: " + e.getMessage());
        }
        return "jms";
    }

    @GetMapping("/jta")
    public String jtaPage(Model model) {
        if (!model.containsAttribute("jtaResult")) {
            model.addAttribute("jtaResult", "");
        }
        return "jta";
    }

    @PostMapping("/jta/process")
    public String processJta(@RequestParam Long produtoId,
                             @RequestParam Integer quantidade,
                             Model model) {
        try {
            transacaoService.processarPedidoComTransacaoDistribuida(produtoId, quantidade);
            model.addAttribute("jtaResult", "Transacao concluida com sucesso (COMMIT). Produto=" + produtoId);
        } catch (Exception e) {
            model.addAttribute("jtaResult", "Falha na transacao (ROLLBACK): " + e.getMessage());
        }
        return "jta";
    }
}

