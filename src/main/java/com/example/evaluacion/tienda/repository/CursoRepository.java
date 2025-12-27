package com.example.evaluacion.tienda.repository;


import com.example.evaluacion.tienda.model.Cursos;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CursoRepository extends JpaRepository<Cursos, Long>  {
    List<Cursos> findByNameContainingIgnoreCase(String name);
}
