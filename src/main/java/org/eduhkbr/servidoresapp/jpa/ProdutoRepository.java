package org.eduhkbr.servidoresapp.jpa;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * EXEMPLO DE REPOSITORY JPA com Spring Data
 *
 * O que este exemplo demonstra:
 * - Interface que estende JpaRepository
 * - Metodos CRUD gerados automaticamente
 * - Query Methods (metodos com nomes convencionais)
 * - JPQL (Java Persistence Query Language)
 * - Queries nativas SQL
 */
@Repository
public interface ProdutoRepository extends JpaRepository<Produto, Long> {

    List<Produto> findByNome(String nome);

    List<Produto> findByPrecoLessThan(Double preco);

    List<Produto> findByAtivoTrue();

    List<Produto> findByNomeContainingIgnoreCaseAndAtivoTrue(String nome);

    @Query("SELECT p FROM Produto p WHERE p.preco BETWEEN :precoMin AND :precoMax")
    List<Produto> buscarPorFaixaDePreco(
        @Param("precoMin") Double precoMin,
        @Param("precoMax") Double precoMax
    );

    @Query("SELECT p FROM Produto p WHERE p.ativo = true ORDER BY p.preco ASC")
    List<Produto> buscarProdutosAtivosOrdenadosPorPreco();

    @Query(
        value = "SELECT * FROM produtos WHERE estoque > 0 AND ativo = 1 LIMIT 10",
        nativeQuery = true
    )
    List<Produto> buscarProdutosEmEstoque();

    @Query("SELECT COUNT(p) FROM Produto p WHERE p.ativo = true")
    Long contarProdutosAtivos();

    @Query("SELECT AVG(p.preco) FROM Produto p WHERE p.ativo = true")
    Double calcularPrecoMedio();
}

