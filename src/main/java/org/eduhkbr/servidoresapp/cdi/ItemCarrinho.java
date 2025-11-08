package org.eduhkbr.servidoresapp.cdi;

import java.io.Serializable;

public class ItemCarrinho implements Serializable {
    static class Item implements Serializable {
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