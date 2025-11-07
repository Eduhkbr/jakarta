package org.eduhkbr.servidoresapp.jms;

import java.io.Serializable;

/**
 * EXEMPLO DE MENSAGEM JMS
 *
 * DTO (Data Transfer Object) para mensagens JMS
 * Representa um pedido que sera enviado via fila/topico
 */
public class PedidoMensagem implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long pedidoId;
    private Long produtoId;
    private String nomeProduto;
    private Integer quantidade;
    private Double valorTotal;

    public PedidoMensagem() {
    }

    public PedidoMensagem(Long pedidoId, Long produtoId, String nomeProduto,
                          Integer quantidade, Double valorTotal) {
        this.pedidoId = pedidoId;
        this.produtoId = produtoId;
        this.nomeProduto = nomeProduto;
        this.quantidade = quantidade;
        this.valorTotal = valorTotal;
    }

    public Long getPedidoId() {
        return pedidoId;
    }

    public void setPedidoId(Long pedidoId) {
        this.pedidoId = pedidoId;
    }

    public Long getProdutoId() {
        return produtoId;
    }

    public void setProdutoId(Long produtoId) {
        this.produtoId = produtoId;
    }

    public String getNomeProduto() {
        return nomeProduto;
    }

    public void setNomeProduto(String nomeProduto) {
        this.nomeProduto = nomeProduto;
    }

    public Integer getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(Integer quantidade) {
        this.quantidade = quantidade;
    }

    public Double getValorTotal() {
        return valorTotal;
    }

    public void setValorTotal(Double valorTotal) {
        this.valorTotal = valorTotal;
    }

    @Override
    public String toString() {
        return "PedidoMensagem{" +
                "pedidoId=" + pedidoId +
                ", produtoId=" + produtoId +
                ", nomeProduto='" + nomeProduto + '\'' +
                ", quantidade=" + quantidade +
                ", valorTotal=" + valorTotal +
                '}';
    }
}

