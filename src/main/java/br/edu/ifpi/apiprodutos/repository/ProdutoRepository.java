package br.edu.ifpi.apiprodutos.repository;

import br.edu.ifpi.apiprodutos.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;
import java.math.BigDecimal;
import java.util.List;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
    List<Produto> findByNomeContainingIgnoreCase(String nome);
    List<Produto> findByQuantidadeLessThan(Integer quantidade);
    List<Produto> findByPrecoLessThanEqual(BigDecimal preco);
    List<Produto> findAllByOrderByPrecoAsc();
}
