package com.product.crud.controller;

import com.product.crud.entity.Produto;
import com.product.crud.repository.ProdutoRepository;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/produtos")
public class ProdutoController {
    private final ProdutoRepository repository;

    public ProdutoController(ProdutoRepository repository) {
        this.repository = repository;
    }

    // POST
    @PostMapping
    public Produto cadastrarProduto(@RequestBody Produto produto) {
        return repository.save(produto);
    }

    //GET
    @GetMapping
    public List<Produto> listaProdutos() {
        return repository.findAll();
    }

    //GET (categoria)
    @GetMapping("/categoria/{categoria}")
    public List<Produto> listarProdutosPorCategoria(@PathVariable String categoria) {
        return repository.findByCategoria(categoria);
    }

    //GET (id)
    @GetMapping("/id/{id}")
    public Produto listarProdutosPorId(@PathVariable Long id) {
        return repository.findById(id).orElse(null);
    }

    // PUT (id)
    @PutMapping ("/id/{id}")
    public ResponseEntity<Produto> alterarProduto(@PathVariable Long id, @RequestBody Produto produtoNovo) {
        return repository.findById(id).map(produtoExistente -> {
            produtoExistente.setNome(produtoNovo.getNome());
            produtoExistente.setCodigo(produtoNovo.getCodigo());
            produtoExistente.setPreco(produtoNovo.getPreco());
            produtoExistente.setDescricao(produtoNovo.getDescricao());
            produtoExistente.setQuantidade(produtoNovo.getQuantidade());
            produtoExistente.setAvaliacao(produtoNovo.getAvaliacao());
            produtoExistente.setCategoria(produtoNovo.getCategoria());

            Produto atualizado = repository.save(produtoExistente);
            return ResponseEntity.ok(atualizado);
        }).orElse(ResponseEntity.notFound().build());
    }

    //DELETE
    @DeleteMapping("/id/{id}")
    public ResponseEntity<Void> deletarProduto(@PathVariable Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
