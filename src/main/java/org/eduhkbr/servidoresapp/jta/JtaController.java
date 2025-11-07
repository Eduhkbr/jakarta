package org.eduhkbr.servidoresapp.jta;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/jta")
public class JtaController {

    private final ITransacaoDistribuidaService transacaoService;

    @Autowired
    public JtaController(ITransacaoDistribuidaService transacaoService) {
        this.transacaoService = transacaoService;
    }

    /**
     * GET /jta/info
     * Informacoes sobre JTA e transacoes distribuidas
     */
    @GetMapping("/info")
    public Map<String, Object> info() {
        Map<String, Object> info = new HashMap<>();
        info.put("tecnologia", "JTA - Jakarta Transaction API");
        info.put("descricao", "Gerenciamento de transacoes distribuidas");
        info.put("recursos", new String[]{"Banco de Dados (JPA/H2)", "Mensageria (JMS/Artemis)"});
        info.put("protocolo", "Two-Phase Commit (2PC)");
        info.put("garantia", "ACID (Atomicidade, Consistencia, Isolamento, Durabilidade)");
        info.put("xa_completo", false);
        info.put("nota", "Para XA completo, necessita DataSource XA e Transaction Manager (Atomikos/Narayana)");
        info.put("status", "Transacao gerenciada por Spring @Transactional");

        return info;
    }

    /**
     * POST /jta/processar-pedido
     * Processa pedido com transacao distribuida
     *
     * Body:
     * {
     *   "produtoId": 1,
     *   "quantidade": 2
     * }
     *
     * Operacoes na mesma transacao:
     * 1. Atualiza estoque no BANCO DE DADOS
     * 2. Envia mensagem para JMS
     *
     * Se QUALQUER operacao falhar -> ROLLBACK em AMBOS
     * Se TUDO funcionar -> COMMIT em AMBOS
     */
    @PostMapping("/processar-pedido")
    public Map<String, Object> processarPedido(@RequestBody Map<String, Object> request) {
        System.out.println("\n[JTA Controller] ==========================================");
        System.out.println("[JTA Controller] Iniciando processamento com JTA");

        Long produtoId = getLongValue(request, "produtoId", 1L);
        Integer quantidade = getIntValue(request, "quantidade", 1);

        try {
            transacaoService.processarPedidoComTransacaoDistribuida(produtoId, quantidade);

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("mensagem", "Pedido processado com SUCESSO!");
            response.put("transacao", "COMMIT em BANCO + JMS");
            response.put("produtoId", produtoId);
            response.put("quantidade", quantidade);
            response.put("operacoes", new String[]{
                "1. Estoque atualizado no banco de dados",
                "2. Mensagem enviada para fila JMS"
            });
            response.put("info", "Verifique os logs para detalhes da transacao distribuida!");

            System.out.println("[JTA Controller] ==========================================\n");
            return response;

        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("erro", e.getMessage());
            response.put("transacao", "ROLLBACK em BANCO + JMS");
            response.put("info", "Nenhuma alteracao foi persistida devido ao erro!");

            System.err.println("[JTA Controller] ERRO: " + e.getMessage());
            System.out.println("[JTA Controller] ==========================================\n");

            return response;
        }
    }

    /**
     * POST /jta/teste-rollback
     * Testa rollback da transacao distribuida
     *
     * Usa produto ID 9999 (nao existe) para forcar erro
     */
    @PostMapping("/teste-rollback")
    public Map<String, Object> testeRollback() {
        System.out.println("\n[JTA Controller] ==========================================");
        System.out.println("[JTA Controller] TESTE DE ROLLBACK - Produto inexistente");

        try {
            transacaoService.processarPedidoComTransacaoDistribuida(9999L, 1);

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("mensagem", "Nao deveria chegar aqui!");

            return response;

        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("mensagem", "ROLLBACK executado com sucesso!");
            response.put("erro_esperado", e.getMessage());
            response.put("transacao", "ROLLBACK - Nenhuma alteracao foi persistida");
            response.put("info", "Este erro era esperado para demonstrar o ROLLBACK!");
            response.put("detalhes", new String[]{
                "1. Tentou buscar produto ID 9999 (nao existe)",
                "2. Lancou excecao",
                "3. @Transactional fez ROLLBACK automatico",
                "4. NENHUM dado foi alterado no banco",
                "5. NENHUMA mensagem foi enviada ao JMS"
            });

            System.out.println("[JTA Controller] ==========================================\n");
            return response;
        }
    }

    /**
     * POST /jta/teste-estoque-insuficiente
     * Testa rollback por estoque insuficiente
     */
    @PostMapping("/teste-estoque-insuficiente")
    public Map<String, Object> testeEstoqueInsuficiente(@RequestBody Map<String, Object> request) {
        System.out.println("\n[JTA Controller] ==========================================");
        System.out.println("[JTA Controller] TESTE - Estoque insuficiente");

        Long produtoId = getLongValue(request, "produtoId", 1L);
        Integer quantidade = getIntValue(request, "quantidade", 9999); // Quantidade absurda

        try {
            transacaoService.processarPedidoComTransacaoDistribuida(produtoId, quantidade);

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);

            return response;

        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("mensagem", "ROLLBACK por estoque insuficiente!");
            response.put("erro", e.getMessage());
            response.put("transacao", "ROLLBACK - Protecao ACID funcionou!");
            response.put("info", "A transacao distribuida garantiu que NADA foi alterado!");

            System.out.println("[JTA Controller] ==========================================\n");
            return response;
        }
    }

    /**
     * GET /jta/exemplo-xa
     * Explicacao sobre XA (eXtended Architecture)
     */
    @GetMapping("/exemplo-xa")
    public Map<String, Object> exemploXA() {
        Map<String, Object> response = new HashMap<>();

        response.put("titulo", "XA - eXtended Architecture (Transacoes Distribuidas)");

        response.put("o_que_e", "Protocolo padrao para coordenar transacoes entre multiplos recursos");

        response.put("recursos_xa", new String[]{
            "XA DataSource (banco de dados)",
            "XA JMS ConnectionFactory (mensageria)",
            "XA Resource Manager (outros sistemas)"
        });

        response.put("two_phase_commit", new String[]{
            "Fase 1 - PREPARE: Todos os recursos preparam a transacao",
            "Fase 2 - COMMIT/ROLLBACK: Todos comitam ou fazem rollback juntos"
        });

        response.put("implementacoes", new String[]{
            "Atomikos - Transaction Manager open source",
            "Narayana (JBoss/WildFly) - Red Hat",
            "WebLogic Transaction Manager - Oracle",
            "WebSphere Transaction Manager - IBM"
        });

        response.put("configuracao_completa_xa", new String[]{
            "1. Adicionar dependencia: Atomikos ou Narayana",
            "2. Configurar DataSource XA",
            "3. Configurar JMS ConnectionFactory XA",
            "4. Configurar Transaction Manager",
            "5. Usar @Transactional do Spring"
        });

        response.put("nossa_implementacao", "Spring @Transactional (simplificado)");
        response.put("nota", "Para producao enterprise, usar servidores como JBoss/WebLogic que tem XA nativo");

        return response;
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
}

