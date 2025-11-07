package org.eduhkbr.servidoresapp.jpa;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class ProdutoService implements IProdutoService {

    private final ProdutoRepository repository;

    @Autowired
    public ProdutoService(ProdutoRepository repository) {
        this.repository = repository;
    }

    @Override
    @Transactional
    public Produto salvar(Produto produto) {
        System.out.println("[JPA Service] Salvando produto: " + produto.getNome());
        return repository.save(produto);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Produto> listarTodos() {
        System.out.println("[JPA Service] Listando todos os produtos");
        return repository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Produto> buscarPorId(Long id) {
        System.out.println("[JPA Service] Buscando produto ID: " + id);
        return repository.findById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Produto> buscarPorNome(String nome) {
        System.out.println("[JPA Service] Buscando produtos com nome: " + nome);
        return repository.findByNome(nome);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Produto> buscarAtivos() {
        System.out.println("[JPA Service] Buscando produtos ativos");
        return repository.findByAtivoTrue();
    }

    @Override
    @Transactional
    public Produto atualizar(Long id, Produto produtoAtualizado) {
        System.out.println("[JPA Service] Atualizando produto ID: " + id);

        Produto produto = repository.findById(id)
            .orElseThrow(() -> new RuntimeException("Produto nao encontrado: " + id));

        produto.setNome(produtoAtualizado.getNome());
        produto.setPreco(produtoAtualizado.getPreco());
        produto.setDescricao(produtoAtualizado.getDescricao());
        produto.setEstoque(produtoAtualizado.getEstoque());
        produto.setAtivo(produtoAtualizado.getAtivo());

        return repository.save(produto);
    }

    @Override
    @Transactional
    public void deletar(Long id) {
        System.out.println("[JPA Service] Deletando produto ID: " + id);
        repository.deleteById(id);
    }

    @Override
    @Transactional
    public void inativar(Long id) {
        System.out.println("[JPA Service] Inativando produto ID: " + id);

        Produto produto = repository.findById(id)
            .orElseThrow(() -> new RuntimeException("Produto nao encontrado: " + id));

        produto.setAtivo(false);
    }

    @Override
    @Transactional
    public void adicionarEstoque(Long id, Integer quantidade) {
        System.out.println("[JPA Service] Adicionando " + quantidade + " unidades ao produto ID: " + id);

        Produto produto = repository.findById(id)
            .orElseThrow(() -> new RuntimeException("Produto nao encontrado: " + id));

        produto.setEstoque(produto.getEstoque() + quantidade);
    }

    @Override
    @Transactional
    public void removerEstoque(Long id, Integer quantidade) {
        System.out.println("[JPA Service] Removendo " + quantidade + " unidades do produto ID: " + id);

        Produto produto = repository.findById(id)
            .orElseThrow(() -> new RuntimeException("Produto nao encontrado: " + id));

        if (produto.getEstoque() < quantidade) {
            throw new RuntimeException("Estoque insuficiente. Disponivel: " + produto.getEstoque());
        }

        produto.setEstoque(produto.getEstoque() - quantidade);
    }
}

