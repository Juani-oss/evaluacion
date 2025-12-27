package com.example.evaluacion.tienda.repository;

import com.example.evaluacion.tienda.model.Cursos;
import com.example.evaluacion.tienda.model.Inscripciones;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface InscripcionesRepository extends JpaRepository <Inscripciones, Long> {
    List<Inscripciones> findByFechaContainingIgnoreCase(String fecha);
}
