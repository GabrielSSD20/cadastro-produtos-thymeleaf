package com.example.cadastroprodutos.service;

import com.example.cadastroprodutos.model.Produto;
import com.example.cadastroprodutos.repository.ProdutoRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProdutoService {
    private final ProdutoRepository repository;

    public ProdutoService(ProdutoRepository repository) {
        this.repository = repository;
    }

    public Produto salvar(Produto produto) {
        return repository.save(produto);
    }

    public List<Produto> listarTodos() {
        return repository.findAll();
    }

    public List<Produto> buscar(String termo) {
        if (termo == null || termo.isBlank()) return listarTodos();
        return repository.buscarPorNomeOuCategoria(termo.trim());
    }

    public void remover(Long id) {
        repository.deleteById(id);
    }

    public long contar() {
        return repository.count();
    }
}
