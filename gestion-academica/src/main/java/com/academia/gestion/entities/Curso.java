package com.academia.gestion.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Curso {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idCurso;  // La clave primaria generada automáticamente

    private String nombreMateria;
    private Integer creditos;
    private String semestre;
    private String ciclo;

    @ManyToOne
    @JoinColumn(name = "id_profesor")
    private Profesor profesor;
}
