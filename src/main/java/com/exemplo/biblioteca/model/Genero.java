package com.exemplo.biblioteca.model;

import jakarta.persistence.*;

@Entity
public class Genero{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;

    public Genero(){}

    public Long getId(){ return id; }
    public void setId(Long Id){ this.id = id; }

    public String getNome(){ return nome; }
    public void setNome(String nome){ this.nome = nome; }
}