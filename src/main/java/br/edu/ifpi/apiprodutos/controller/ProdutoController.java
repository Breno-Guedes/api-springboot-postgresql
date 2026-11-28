package br.edu.ifpi.apiprodutos.controller;

import java.net.URI;
import java.util.List;
import java.math.BigDecimal;
import org.springframework.http.HttpStatus;
import br.edu.ifpi.apiprodutos.model.Produto;
import br.edu.ifpi.apiprodutos.service.ProdutoService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {
    private final ProdutoService produtoService;

    public ProdutoController(ProdutoService produtoService) {
        this.produtoService = produtoService;
    }

    @PostMapping
    public ResponseEntity<Produto> cadastrar(@Valid @RequestBody Produto produto) {
        Produto salvo = produtoService.cadastrar(produto);
        return ResponseEntity.created(URI.create("/produtos/" + salvo.getId())).body(salvo);
    }

    @GetMapping
    public List<Produto> listar() {
        return produtoService.listar();
    }

    @GetMapping("/busca")
    public List<Produto> buscarPorNome(@RequestParam String nome) {
        return produtoService.buscarPorNome(nome);
    }

    @GetMapping("/estoque-baixo")
    public List<Produto> listarEstoqueBaixo() {
        return produtoService.listarEstoqueBaixo();
    }

    @GetMapping("/preco")
    public List<Produto> buscarPorPrecoMaximo(@RequestParam BigDecimal max) {
        return produtoService.buscarPorPrecoMaximo(max);
    }

    @GetMapping("/ordenados")
    public List<Produto> listarOrdenadosPorPreco() {
        return produtoService.listarOrdenadosPorPreco();
    }

    @GetMapping("/{id}")
    public Produto buscarPorId(@PathVariable Long id) {
        return produtoService.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public Produto atualizar(@PathVariable Long id, @Valid @RequestBody Produto produto) {
        return produtoService.atualizar(id, produto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluir(@PathVariable Long id) {
        produtoService.excluir(id);
    }
}
