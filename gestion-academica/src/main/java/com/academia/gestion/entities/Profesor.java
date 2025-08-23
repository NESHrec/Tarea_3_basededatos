package com.academia.gestion.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Profesor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idProfesor;  // La clave primaria generada automáticamente

    private String nombreCompleto;
    private String correo;
}
