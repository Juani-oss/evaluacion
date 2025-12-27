package com.example.evaluacion.tienda.controller;

import com.example.evaluacion.tienda.model.Inscripciones;
import com.example.evaluacion.tienda.model.User;
import com.example.evaluacion.tienda.service.InscripcionesService;
import com.example.evaluacion.tienda.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/inscripciones")
public class InscripcionesController {

    @Autowired
    private InscripcionesService inscripcionesService;

    // ===============================
// LISTAR INSCRIPCIONES
// ===============================
    @GetMapping
    public String listInscripciones(
            @RequestParam(name = "buscarInscripciones", required = false, defaultValue = "") String name,
            Model model) {

        List<Inscripciones> inscripciones = inscripcionesService.findInscripcionByName(name);
        model.addAttribute("inscripciones", inscripciones);
        model.addAttribute("name", name);

        return "pages/inscripcionList";
    }

    // ===============================
// FORMULARIO NUEVA INSCRIPCIÓN
// ===============================
    @GetMapping("/formInscripcion")
    public String formularioInscripcion(Model model) {
        model.addAttribute("inscripcion", new Inscripciones());
        return "pages/inscripcionForm";
    }

    // ===============================
// GUARDAR / ACTUALIZAR INSCRIPCIÓN
// ===============================
    @PostMapping("/saveInscripcion")
    public String saveInscripcion(@Valid @ModelAttribute Inscripciones inscripcion) {

        if (inscripcion.getId() != null) {
            inscripcionesService.updateInscripcion(inscripcion.getId(), inscripcion);
        } else {
            inscripcionesService.saveInscripcion(inscripcion);
        }

        return "redirect:/inscripciones";
    }

    // ===============================
// FORMULARIO EDITAR INSCRIPCIÓN
// ===============================
    @GetMapping("/update/{id}")
    public String updateInscripcion(@PathVariable Long id, Model model) {
        Optional<Inscripciones> inscripciones = inscripcionesService.buscarInscripcionById(id);
        model.addAttribute("inscripciones", inscripciones);
        return "pages/inscripcionForm";
    }

    // ===============================
// ELIMINAR INSCRIPCIÓN
// ===============================
    @PostMapping("/delete/{id}")
    public String deleteInscripcionById(@PathVariable Long id) {
        inscripcionesService.deleteInscripcionById(id);
        return "redirect:/inscripciones";
    }

}
