package com.exemplo.biblioteca.repository;

import com.exemplo.biblioteca.model.Genero;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GeneroRepository extends JpaRepository<Genero, Long> {

    Optional<Genero> findByNome(String nome);

    List<Genero> findByNomeContainingIgnoreCase(String nome);

    List<Genero> findAllByOrderByNomeAsc();

    boolean existsByNome(String nome);
}