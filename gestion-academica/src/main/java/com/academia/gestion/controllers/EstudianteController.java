package com.academia.gestion.controllers;

import com.academia.gestion.entities.Estudiante;
import com.academia.gestion.services.EstudianteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/estudiantes")
public class EstudianteController {

    @Autowired
    private EstudianteService estudianteService;

    // Crear un nuevo estudiante
    @PostMapping("/")
    public Estudiante crearEstudiante(@RequestBody Estudiante estudiante) {
        return estudianteService.crearEstudiante(estudiante);
    }

    // Obtener todos los estudiantes
    @GetMapping("/")
    public List<Estudiante> obtenerTodosEstudiantes() {
        return estudianteService.obtenerTodosEstudiantes();
    }

    // Obtener un estudiante por su carnet
    @GetMapping("/{carnet}")
    public Optional<Estudiante> obtenerEstudiantePorCarnet(@PathVariable String carnet) {
        return estudianteService.obtenerEstudiantePorCarnet(carnet);
    }

    // Actualizar un estudiante
    @PutMapping("/{carnet}")
    public Estudiante actualizarEstudiante(@PathVariable String carnet, @RequestBody Estudiante estudiante) {
        return estudianteService.actualizarEstudiante(carnet, estudiante);
    }

    // Eliminar un estudiante
    @DeleteMapping("/{carnet}")
    public void eliminarEstudiante(@PathVariable String carnet) {
        estudianteService.eliminarEstudiante(carnet);
    }
}
