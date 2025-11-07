package org.eduhkbr.servidoresapp.jpa;

import java.util.List;
import java.util.Optional;

public interface IProdutoService {
    Produto salvar(Produto produto);
    List<Produto> listarTodos();
    Optional<Produto> buscarPorId(Long id);
    List<Produto> buscarPorNome(String nome);
    List<Produto> buscarAtivos();
    Produto atualizar(Long id, Produto produtoAtualizado);
    void deletar(Long id);
    void inativar(Long id);
    void adicionarEstoque(Long id, Integer quantidade);
    void removerEstoque(Long id, Integer quantidade);
}

