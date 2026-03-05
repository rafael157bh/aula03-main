package com.exemplo.biblioteca.controller;

import com.exemplo.biblioteca.model.Livro;
import com.exemplo.biblioteca.repository.LivroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/livros")
public class LivroController {

    @Autowired
    private LivroRepository livroRepository;


    @GetMapping
    public List<Livro> listarTodos() {
        return livroRepository.findAll();
    }


    @PostMapping
    public Livro salvar(@RequestBody Livro livro) {
        return livroRepository.save(livro);
    }


    @GetMapping("/{id}")
    public Livro buscarPorId(@PathVariable Long id) {
        return livroRepository.findById(id).orElse(null);
    }


    @GetMapping("/estoque-baixo")
    public List<Livro> verificarEstoqueBaixo(@RequestParam int limite) {
        return livroRepository.findByQuantidadeLessThan(limite);
    }


    @PatchMapping("/{id}/atualizar-estoque")
    public Livro atualizarEstoque(@PathVariable Long id, @RequestParam int novaQuantidade) {
        return livroRepository.findById(id).map(livro -> {
            livro.setQuantidade(novaQuantidade);
            return livroRepository.save(livro);
        }).orElse(null);
    }


    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        livroRepository.deleteById(id);
    }
}