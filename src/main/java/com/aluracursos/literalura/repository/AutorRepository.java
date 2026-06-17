package com.aluracursos.literalura.repository;

import com.aluracursos.literalura.model.Autor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface AutorRepository extends JpaRepository<Autor, Long> {

    Optional<Autor> findByNombre(String nombre);

    @Query("SELECT a from Autor a WHERE a.anoNacimiento <= :ano AND a.anoDefuncion IS NULL OR a.anoDefuncion >= :ano")
    List<Autor> findAutoresVivosEnAno(@Param("ano") Integer ano);
}
