package org.eduhkbr.servidoresapp.jta;

import org.eduhkbr.servidoresapp.jpa.Produto;
import org.eduhkbr.servidoresapp.jpa.ProdutoRepository;
import org.eduhkbr.servidoresapp.jms.PedidoMensagem;
import org.eduhkbr.servidoresapp.jms.IPedidoProducer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * EXEMPLO DE JTA (Jakarta Transaction API)
 *
 * Demonstra: Transacoes distribuidas coordenando multiplos recursos
 * Recursos: Banco de dados + JMS (mensageria)
 * Protocolo: Two-Phase Commit (2PC)
 * Garantia: Atomicidade ACID entre recursos
 */
@Service
public class TransacaoDistribuidaService implements ITransacaoDistribuidaService {

    private final ProdutoRepository produtoRepository;
    private final IPedidoProducer pedidoProducer;

    @Autowired
    public TransacaoDistribuidaService(ProdutoRepository produtoRepository, IPedidoProducer pedidoProducer) {
        this.produtoRepository = produtoRepository;
        this.pedidoProducer = pedidoProducer;
    }

    /**
     * Processa pedido com transacao distribuida
     *
     * @Transactional coordena:
     * 1. Atualizacao no banco (JPA)
     * 2. Envio de mensagem (JMS)
     *
     * Se QUALQUER operacao falhar: ROLLBACK em AMBOS
     * Se TUDO suceder: COMMIT em AMBOS
     *
     * IMPORTANTE: Para JTA completo, precisa:
     * - DataSource XA-aware
     * - JMS ConnectionFactory XA-aware
     * - Transaction Manager (Narayana, Atomikos)
     *
     * Em Spring Boot simples: transacao apenas no banco
     * Em JBoss/WebSphere: JTA completo e nativo
     */
    @Transactional
    public void processarPedidoComTransacaoDistribuida(Long produtoId, Integer quantidade) {

        System.out.println("[JTA] ========================================");
        System.out.println("[JTA] Iniciando TRANSACAO DISTRIBUIDA");
        System.out.println("[JTA] Produto: " + produtoId + ", Quantidade: " + quantidade);
        System.out.println("[JTA] ========================================");

        try {
            // OPERACAO 1: Atualizar estoque no BANCO DE DADOS
            System.out.println("[JTA] [Fase 1] Atualizando estoque no BANCO...");

            Produto produto = produtoRepository.findById(produtoId)
                .orElseThrow(() -> new RuntimeException("Produto nao encontrado: " + produtoId));

            System.out.println("[JTA] Produto: " + produto.getNome());
            System.out.println("[JTA] Estoque atual: " + produto.getEstoque());

            if (produto.getEstoque() < quantidade) {
                throw new RuntimeException("Estoque insuficiente! Disponivel: " +
                    produto.getEstoque() + ", Solicitado: " + quantidade);
            }

            produto.setEstoque(produto.getEstoque() - quantidade);
            produtoRepository.save(produto);

            Long teste = Long.valueOf("T");

            System.out.println("[JTA] Estoque atualizado para: " + produto.getEstoque());
            System.out.println("[JTA] [Fase 1] BANCO atualizado com sucesso!");

            // OPERACAO 2: Enviar mensagem para FILA JMS
            System.out.println("[JTA] [Fase 2] Enviando mensagem para JMS...");

            PedidoMensagem pedido = new PedidoMensagem(
                System.currentTimeMillis(),
                produtoId,
                produto.getNome(),
                quantidade,
                produto.getPreco() * quantidade
            );

            pedidoProducer.enviarPedidoParaFila(pedido);

            System.out.println("[JTA] [Fase 2] Mensagem JMS enviada!");

            // Se chegar aqui: COMMIT em AMBOS
            System.out.println("[JTA] ========================================");
            System.out.println("[JTA] TRANSACAO DISTRIBUIDA CONCLUIDA!");
            System.out.println("[JTA] COMMIT em: BANCO + JMS");
            System.out.println("[JTA] ========================================");

        } catch (Exception e) {
            // Se falhar: ROLLBACK em AMBOS
            System.err.println("[JTA] ========================================");
            System.err.println("[JTA] ERRO na transacao!");
            System.err.println("[JTA] ROLLBACK em: BANCO + JMS");
            System.err.println("[JTA] Motivo: " + e.getMessage());
            System.err.println("[JTA] ========================================");

            throw new RuntimeException("Falha na transacao distribuida", e);
        }
    }

    /**
     * Transacao simples (apenas banco) para comparacao
     */
    @Transactional
    public void atualizarEstoqueSimples(Long produtoId, Integer quantidade) {
        System.out.println("[Transacao Local] Atualizando estoque (apenas BANCO)");

        Produto produto = produtoRepository.findById(produtoId)
            .orElseThrow(() -> new RuntimeException("Produto nao encontrado"));

        produto.setEstoque(produto.getEstoque() - quantidade);
        produtoRepository.save(produto);

        System.out.println("[Transacao Local] COMMIT apenas no banco.");
    }
}

