package org.eduhkbr.servidoresapp.cdi;

import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * EXEMPLO DE CDI - REQUEST SCOPED BEAN
 *
 * Demonstra: Bean com escopo de requisicao HTTP
 * Ciclo de vida: Nova instancia a cada requisicao, destruida no fim
 *
 * IMPORTANTE: @RequestScoped funciona nativamente em JBoss/WildFly/WebSphere
 * Em Spring Boot, use @org.springframework.web.context.annotation.RequestScope
 */
@Named
@RequestScoped
public class CarrinhoComprasBean implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long carrinhoId;
    private Integer quantidadeItens;
    private Double valorTotal;

    // Lista de itens no carrinho
    private List<Item> itens;

    public CarrinhoComprasBean() {
        System.out.println("[CDI] Criando CarrinhoComprasBean (Request Scoped)");
        this.quantidadeItens = 0;
        this.valorTotal = 0.0;
        this.carrinhoId = System.currentTimeMillis();
        this.itens = new ArrayList<>();
    }

    /**
     * Adiciona item ao carrinho
     */
    public void adicionarItem(String produto, Double preco) {
        System.out.println("[CDI] Adicionando: " + produto + " - R$ " + preco);
        Item item = new Item(produto, preco);
        itens.add(item);
        quantidadeItens++;
        valorTotal += preco;
    }

    /**
     * Remove item do carrinho (remove a primeira ocorrencia com o preco informado)
     */
    public void removerItem(Double preco) {
        if (quantidadeItens > 0 && preco != null) {
            System.out.println("[CDI] Removendo item - R$ " + preco);
            Iterator<Item> it = itens.iterator();
            while (it.hasNext()) {
                Item item = it.next();
                if (item.getPreco().equals(preco)) {
                    it.remove();
                    quantidadeItens--;
                    valorTotal -= preco;
                    break; // remove apenas a primeira ocorrencia
                }
            }
            if (quantidadeItens < 0) quantidadeItens = 0;
            if (valorTotal < 0) valorTotal = 0.0;
        }
    }

    /**
     * Remove item pelo índice (0-based). Se índice inválido, não faz nada.
     */
    public void removerPorIndice(int index) {
        if (index >= 0 && index < itens.size()) {
            Item item = itens.remove(index);
            System.out.println("[CDI] Removendo item por indice: " + index + " -> " + item);
            quantidadeItens = Math.max(0, quantidadeItens - 1);
            if (item.getPreco() != null) {
                valorTotal = Math.max(0.0, valorTotal - item.getPreco());
            }
        } else {
            System.out.println("[CDI] Indice invalido para remocao: " + index);
        }
    }

    public void limpar() {
        System.out.println("[CDI] Limpando carrinho");
        quantidadeItens = 0;
        valorTotal = 0.0;
        itens.clear();
    }

    // Getters

    public Long getCarrinhoId() {
        return carrinhoId;
    }

    public Integer getQuantidadeItens() {
        return quantidadeItens;
    }

    public Double getValorTotal() {
        return valorTotal;
    }

    public List<Item> getItens() {
        return itens;
    }

    @Override
    public String toString() {
        return "CarrinhoComprasBean{" +
                "carrinhoId=" + carrinhoId +
                ", quantidadeItens=" + quantidadeItens +
                ", valorTotal=" + valorTotal +
                ", itens=" + itens +
                '}';
    }

    // Classe interna representando um item no carrinho
    public static class Item implements Serializable {
        private String produto;
        private Double preco;

        public Item() {
        }

        public Item(String produto, Double preco) {
            this.produto = produto;
            this.preco = preco;
        }

        public String getProduto() {
            return produto;
        }

        public void setProduto(String produto) {
            this.produto = produto;
        }

        public Double getPreco() {
            return preco;
        }

        public void setPreco(Double preco) {
            this.preco = preco;
        }

        @Override
        public String toString() {
            return "Item{" +
                    "produto='" + produto + '\'' +
                    ", preco=" + preco +
                    '}';
        }
    }
}
