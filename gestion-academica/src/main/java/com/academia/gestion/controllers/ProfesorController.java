package com.academia.gestion.controllers;

import com.academia.gestion.entities.Profesor;
import com.academia.gestion.services.ProfesorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/profesores")
public class ProfesorController {

    @Autowired
    private ProfesorService profesorService;

    // Crear un nuevo profesor
    @PostMapping("/")
    public Profesor crearProfesor(@RequestBody Profesor profesor) {
        System.out.println("Creando profesor: " + profesor);  // Log para crear profesor
        return profesorService.crearProfesor(profesor);
    }

    // Obtener todos los profesores
    @GetMapping("/")
    public List<Profesor> obtenerTodosProfesores() {
        System.out.println("Obteniendo todos los profesores");  // Log para obtener todos los profesores
        return profesorService.obtenerTodosProfesores();
    }

    // Obtener un profesor por su ID
    @GetMapping("/{id}")
    public Optional<Profesor> obtenerProfesorPorId(@PathVariable Integer id) {
        System.out.println("Obteniendo profesor con ID: " + id);  // Log para obtener profesor por ID
        return profesorService.obtenerProfesorPorId(id);
    }

    // Actualizar un profesor
    @PutMapping("/{id}")
    public Profesor actualizarProfesor(@PathVariable Integer id, @RequestBody Profesor profesor) {
        System.out.println("Actualizando profesor con ID: " + id);  // Log para actualizar profesor
        return profesorService.actualizarProfesor(id, profesor);
    }

    // Eliminar un profesor
    @DeleteMapping("/{id}")
    public void eliminarProfesor(@PathVariable Integer id) {
        System.out.println("Eliminando profesor con ID: " + id);  // Log para eliminar profesor
        profesorService.eliminarProfesor(id);
    }
}
