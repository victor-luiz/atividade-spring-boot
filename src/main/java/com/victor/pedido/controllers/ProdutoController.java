package com.victor.pedido.controllers;

import com.victor.pedido.entities.ProdutoEntity;
import com.victor.pedido.repositories.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/produto")
public class ProdutoController {

    @Autowired
    private ProdutoRepository produtoRepository;

    @PostMapping()
    public void salvarProduto(@RequestBody ProdutoEntity produto) {
        produtoRepository.save(produto);
    }

    @GetMapping()
    public List<ProdutoEntity> listarProdutos() {
        return produtoRepository.findAll();
    }
}
