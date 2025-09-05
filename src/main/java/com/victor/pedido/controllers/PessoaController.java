package com.victor.pedido.controllers;

import com.victor.pedido.entities.PessoaEntity;
import com.victor.pedido.repositories.PessoaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping( "/pessoa")
public class PessoaController {

    @Autowired
    private PessoaRepository pessoaRepository;

    @PostMapping
    public void cadastarPessoa(@RequestBody PessoaEntity pessoa) {
        pessoaRepository.save(pessoa);
    }

    @GetMapping()
    public List<PessoaEntity> listarPessoas() {
        return pessoaRepository.findAll();
    }
}
