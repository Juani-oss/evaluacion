package com.example.evaluacion.tienda.service;


import com.example.evaluacion.tienda.model.Cursos;
import com.example.evaluacion.tienda.repository.CursoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class CursoService {

    @Autowired
    private CursoRepository cursoRepository;

    public List<Cursos> findAll() {
        return cursoRepository.findAll();
    }

    public Optional<Cursos> findBookById(Long id) {
        return cursoRepository.findById(id);
    }

    public List<Cursos> findBookByTitle(String name) {
        if (name == null || name.isEmpty()) {
            return cursoRepository.findAll();
        } else {
            return cursoRepository.findByNameContainingIgnoreCase(name);
        }
    }

    public Cursos saveCursos(Cursos cursos) {
        return cursoRepository.save(cursos);
    }

    public Cursos updateCursos(Long id, Cursos cursos) {
       Cursos oldCursos = findBookById(id).orElseThrow(() -> new RuntimeException("Producto no existente"));

        oldCursos.setName(cursos.getName());
        oldCursos.setCupo(cursos.getCupo());


        return cursoRepository.save(oldCursos);
    }

    public void deleteBookById(Long id) {
        Cursos cursos = findBookById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Curso  no encontrado"));
        cursoRepository.deleteById(id);
    }
}
