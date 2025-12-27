package com.example.evaluacion.tienda.controller;

import com.example.evaluacion.tienda.model.Cursos;
import com.example.evaluacion.tienda.service.CursoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/cursos")
public class CursoController {

    @Autowired
    private CursoService cursoService;

    // ===============================
    // LISTAR / BUSCAR CURSOS
    // ===============================
    @GetMapping
    public String findCursos(
            @RequestParam(name = "buscarCursos", required = false) String name,
            Model model) {

        List<Cursos> cursos = cursoService.findBookByTitle(name);
        model.addAttribute("curses", cursos); // COINCIDE con el HTML
        model.addAttribute("name", name);

        return "pages/cursosList";
    }

    // ===============================
    // FORMULARIO NUEVO CURSO
    // ===============================
    @GetMapping("/form")
    public String registerCurso(Model model) {
        model.addAttribute("curse", new Cursos());
        return "pages/cursosForm";
    }

    // ===============================
    // GUARDAR / ACTUALIZAR CURSO
    // ===============================
    @PostMapping("/save")
    public String saveCursos(@Valid @ModelAttribute("curse") Cursos cursos) {
        cursoService.saveCursos(cursos);
        return "redirect:/cursos";
    }

    // ===============================
    // FORMULARIO EDITAR CURSO
    // ===============================
    @GetMapping("/update/{id}")
    public String updateCursos(@PathVariable Long id, Model model) {

        Cursos curse = cursoService.findBookById(id)
                .orElseThrow(() -> new RuntimeException("Curso no encontrado"));

        model.addAttribute("curse", curse);
        return "pages/cursosForm";
    }

    // ===============================
    // ELIMINAR CURSO
    // ===============================
    @PostMapping("/delete/{id}")
    public String deleteCurso(@PathVariable Long id) {
        cursoService.deleteBookById(id);
        return "redirect:/cursos";
    }



    /*metodo para generar listado pdf
    @GetMapping("/pdf")
    public void generarPdf(HttpServletResponse response) throws Exception{
        //CONFIGURAR LA RESPUESTA DEL NAVEGADOR LUEGO DE LA PETICION
        response.setContentType("products/pdf");
        response.setHeader("Content-Disposition", "inline; filename=products.pdf");
        Document document = new Document(PageSize.A4.rotate());
        PdfWriter.getInstance(document, response.getOutputStream());
        //Abrir y escribir en el documento
        document.open();
        document.add(new Paragraph("LISTADO DE PRODUCTOS"));
        document.add(new Paragraph(" "));
        //Crear una tabal que contenga los atributos del libro
        PdfPTable table  = new PdfPTable(7);
        table.setWidthPercentage(100);
        //CABECERA DE LA TABLA
        table.addCell("ID");
        table.addCell("NOMBRE");
        table.addCell("CUPO");



        //TRAER LOS DATOS DE LA BASE
        for(Cursos cursos : cursoService.findAll() ){
            table.addCell(String.valueOf(cursos.getId()));
            table.addCell(cursos.getName());
            table.addCell(cursos.getCupo());

        }


    }*/
}
