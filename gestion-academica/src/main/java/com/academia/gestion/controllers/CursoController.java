package com.academia.gestion.controllers;

import com.academia.gestion.entities.Curso;
import com.academia.gestion.services.CursoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/cursos")
public class CursoController {

    @Autowired
    private CursoService cursoService;

    // Crear un nuevo curso
    @PostMapping("/")
    public Curso crearCurso(@RequestBody Curso curso) {
        return cursoService.crearCurso(curso);
    }

    // Obtener todos los cursos
    @GetMapping("/")
    public List<Curso> obtenerTodosCursos() {
        return cursoService.obtenerTodosCursos();
    }

    // Obtener un curso por su ID
    @GetMapping("/{id}")
    public Optional<Curso> obtenerCursoPorId(@PathVariable Integer id) {
        return cursoService.obtenerCursoPorId(id);
    }

    // Actualizar un curso
    @PutMapping("/{id}")
    public Curso actualizarCurso(@PathVariable Integer id, @RequestBody Curso curso) {
        return cursoService.actualizarCurso(id, curso);
    }

    // Eliminar un curso
    @DeleteMapping("/{id}")
    public void eliminarCurso(@PathVariable Integer id) {
        cursoService.eliminarCurso(id);
    }
}
