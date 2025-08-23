package com.academia.gestion.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Estudiante {

    @Id
    private String carnet;  // La clave primaria

    private String nombre;
    private String apellido;
    private String fechaNacimiento;
}
