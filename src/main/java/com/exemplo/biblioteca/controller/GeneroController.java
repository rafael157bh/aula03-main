package com.exemplo.biblioteca.controller;

import com.exemplo.biblioteca.model.Genero;
import com.exemplo.biblioteca.repository.GeneroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/generos")
public class GeneroController{

    @Autowired
    private GeneroRepository generoRepository;

    @GetMapping
    public List<Genero> listarTodos() {
        return generoRepository.findAll();
    }

    @PostMapping
    public Genero salvar(@RequestBody Genero genero) {
        return generoRepository.save(genero);
    }
}

