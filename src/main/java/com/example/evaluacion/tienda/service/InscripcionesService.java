package com.example.evaluacion.tienda.service;

import com.example.evaluacion.tienda.model.Inscripciones;
import com.example.evaluacion.tienda.repository.InscripcionesRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class InscripcionesService {
    @Autowired
    private InscripcionesRepository inscripcionRepository;

    // ===============================
// LEER TODAS LAS INSCRIPCIONES
// ===============================
    public List<Inscripciones> findAll() {
        return inscripcionRepository.findAll();
    }

    // ===============================
// BUSCAR POR ID
// ===============================
    public Optional<Inscripciones> buscarInscripcionById(Long id) {
        return inscripcionRepository.findById(id);
    }

    // ===============================
// BUSCAR POR NOMBRE
// ===============================
    public List<Inscripciones> findInscripcionByName(String name) {
        if (name == null || name.isEmpty()) {
            return inscripcionRepository.findAll();
        } else {
            return inscripcionRepository.findByFechaContainingIgnoreCase(name);
        }
    }

    // ===============================
// GUARDAR INSCRIPCIÓN
// ===============================
    public Inscripciones saveInscripcion(Inscripciones inscripcion) {
        return inscripcionRepository.save(inscripcion);
    }

    // ===============================
// ACTUALIZAR INSCRIPCIÓN
// ===============================
    public Inscripciones updateInscripcion(Long id, Inscripciones inscripcion) {

        Inscripciones inscripcionExistente = buscarInscripcionById(id)
                .orElseThrow(() -> new RuntimeException("Inscripción no existente"));


        inscripcionExistente.setFecha(inscripcion.getFecha());

        return inscripcionRepository.save(inscripcionExistente);
    }

    // ===============================
// ELIMINAR INSCRIPCIÓN
// ===============================
    public void deleteInscripcionById(Long id) {

        Inscripciones inscripcion = buscarInscripcionById(id)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Inscripción no encontrada"
                        )
                );

        inscripcionRepository.delete(inscripcion);
    }

}
