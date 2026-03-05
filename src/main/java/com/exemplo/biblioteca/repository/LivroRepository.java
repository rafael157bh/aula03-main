package com.exemplo.biblioteca.repository;

import com.exemplo.biblioteca.model.Genero;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LivroRepository extends JpaRepository<Livro, Long> {

    List<Livro> findByQuantidadeLessThan(int limite);

    List<Livro> findByTituloContainingIgnoreCase(String titulo);

    List<Livro> findByAutorNome(String nomeAutor);

    List<Livro> findByGeneroNome(String nomeGenero);

    List<Livro> findByQuantidadeGreaterThan(int quantidade);

    List<Livro> findAllByOrderByTituloAsc();

    Optional<Livro> findByTitulo(String titulo);
}