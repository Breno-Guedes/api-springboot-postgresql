package br.edu.ifpi.apiprodutos.service;

import java.util.List;
import br.edu.ifpi.apiprodutos.model.Produto;
import br.edu.ifpi.apiprodutos.repository.ProdutoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.domain.Sort;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import java.math.BigDecimal;

@Service
public class ProdutoService {
    private final ProdutoRepository produtoRepository;

    public ProdutoService(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    @Transactional
    public Produto cadastrar(Produto produto) {
        // O ID é gerado pelo banco. O JSON recebido não pode definir o ID.
        return produtoRepository.save(produto);
    }

    @Transactional(readOnly = true)
    public List<Produto> listar() {
        return produtoRepository.findAll(Sort.by("id"));
    }

    @Transactional(readOnly = true)
    public List<Produto> buscarPorNome(String nome) {
        return produtoRepository.findByNomeContainingIgnoreCase(nome);
    }

    @Transactional(readOnly = true)
    public List<Produto> listarEstoqueBaixo() {
        return produtoRepository.findByQuantidadeLessThan(5);
    }

    @Transactional(readOnly = true)
    public List<Produto> buscarPorPrecoMaximo(BigDecimal max) {
        return produtoRepository.findByPrecoLessThanEqual(max);
    }

    @Transactional(readOnly = true)
    public List<Produto> listarOrdenadosPorPreco() {
        return produtoRepository.findAllByOrderByPrecoAsc();
    }

    @Transactional(readOnly = true)
    public Produto buscarPorId(Long id) {
        return produtoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Produto não encontrado"));
    }

    @Transactional
    public Produto atualizar(Long id, Produto dados) {
        Produto existente = buscarPorId(id);
        existente.setNome(dados.getNome());
        existente.setPreco(dados.getPreco());
        existente.setQuantidade(dados.getQuantidade());
        existente.setMarca(dados.getMarca());
        existente.setGarantiaMeses(dados.getGarantiaMeses());
        return produtoRepository.save(existente);
    }

    @Transactional
    public void excluir(Long id) {
        Produto existente = buscarPorId(id);
        produtoRepository.delete(existente);
    }
}
