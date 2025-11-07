package org.eduhkbr.servidoresapp.ejb;

import org.eduhkbr.servidoresapp.jpa.Produto;
import java.util.List;

public interface IProdutoEJB {
    List<Produto> buscarTodos();
    Produto salvar(Produto produto);
    Double calcularPrecoComDesconto(Double preco, Double percentualDesconto);
    boolean validarProduto(Produto produto);
}

