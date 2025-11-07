package org.eduhkbr.servidoresapp.ejb;

import jakarta.ejb.Stateless;
import org.eduhkbr.servidoresapp.jpa.Produto;
import org.eduhkbr.servidoresapp.jpa.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

/*
 *
 * Demonstra: Session Bean sem estado
 * Caracteristicas: Pooling automatico, transacoes gerenciadas, alta performance
 *
 * IMPORTANTE: @Stateless funciona nativamente em JBoss/WildFly/WebSphere
 * Em Spring Boot, serve como exemplo didatico
 */
@Stateless
public class ProdutoEJB implements IProdutoEJB {

    private final ProdutoRepository repository;

    public ProdutoEJB(ProdutoRepository repository) {
        this.repository = repository;
    }

    /**
     * Busca todos os produtos
     * Metodo stateless - cada chamada e independente
     */
    public List<Produto> buscarTodos() {
        System.out.println("[EJB Stateless] Buscando todos os produtos");
        return repository.findAll();
    }

    /**
     * Salva produto com transacao gerenciada pelo container
     */
    public Produto salvar(Produto produto) {
        System.out.println("[EJB Stateless] Salvando produto: " + produto.getNome());
        return repository.save(produto);
    }

    /**
     * Calcula desconto - logica de negocio pura
     */
    public Double calcularPrecoComDesconto(Double preco, Double percentualDesconto) {
        System.out.println("[EJB Stateless] Calculando desconto de " + percentualDesconto + "%");

        if (percentualDesconto < 0 || percentualDesconto > 100) {
            throw new IllegalArgumentException("Desconto deve estar entre 0 e 100");
        }

        return preco * (1 - percentualDesconto / 100);
    }

    /**
     * Valida produto - regra de negocio
     */
    public boolean validarProduto(Produto produto) {
        System.out.println("[EJB Stateless] Validando produto");

        if (produto.getNome() == null || produto.getNome().isEmpty()) {
            return false;
        }

        if (produto.getPreco() == null || produto.getPreco() <= 0) {
            return false;
        }

        return true;
    }
}

