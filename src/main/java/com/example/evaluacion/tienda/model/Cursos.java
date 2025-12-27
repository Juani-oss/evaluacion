package com.example.evaluacion.tienda.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "cursos")
public class Cursos {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre no puede estar vacío")
    @Pattern(
            regexp = "^[A-Z ]+$",
            message = "El nombre solo debe contener letras MAYÚSCULAS"
    )
    private String name;

    @NotBlank(message = "El código no puede estar vacío")
    @Pattern(
            regexp = "^PI-\\d{5}$",
            message = "El código debe iniciar con PI- y tener 5 números (Ej: PI-12345)"
    )
    private String cupo;






}
