package com.exemplo.biblioteca.controller;

import com.exemplo.biblioteca.model.Pessoa;
import com.exemplo.biblioteca.repository.PessoaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pessoas")
public class PessoaController {

    @Autowired
    private PessoaRepository pessoaRepository;


    @GetMapping
    public List<Pessoa> listarTodas() {
        return pessoaRepository.findAll();
    }


    @PostMapping
    public Pessoa salvar(@RequestBody Pessoa pessoa) {
        return pessoaRepository.save(pessoa);
    }

    @GetMapping("/documento/{num}")
    public Pessoa buscarPorDocumento(@PathVariable String num) {
        return pessoaRepository.findByCpf(num);
    }


    @GetMapping("/busca")
    public List<Pessoa> buscarPorNome(@RequestParam String nome) {
        return pessoaRepository.findByNomeContainingIgnoreCase(nome);
    }


    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        pessoaRepository.deleteById(id);
    }
}