package org.eduhkbr.servidoresapp.jta;

public interface ITransacaoDistribuidaService {
    void processarPedidoComTransacaoDistribuida(Long produtoId, Integer quantidade);
    void atualizarEstoqueSimples(Long produtoId, Integer quantidade);
}

