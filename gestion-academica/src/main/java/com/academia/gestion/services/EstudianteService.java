package com.academia.gestion.services;

import com.academia.gestion.entities.Estudiante;
import com.academia.gestion.repositories.EstudianteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EstudianteService {

    @Autowired
    private EstudianteRepository estudianteRepository;

    // Crear un nuevo estudiante
    public Estudiante crearEstudiante(Estudiante estudiante) {
        return estudianteRepository.save(estudiante);
    }

    // Obtener todos los estudiantes
    public List<Estudiante> obtenerTodosEstudiantes() {
        return estudianteRepository.findAll();
    }

    // Obtener un estudiante por su carnet
    public Optional<Estudiante> obtenerEstudiantePorCarnet(String carnet) {
        return estudianteRepository.findById(carnet);
    }

    // Actualizar un estudiante
    public Estudiante actualizarEstudiante(String carnet, Estudiante estudiante) {
        estudiante.setCarnet(carnet);
        return estudianteRepository.save(estudiante);
    }

    // Eliminar un estudiante
    public void eliminarEstudiante(String carnet) {
        estudianteRepository.deleteById(carnet);
    }
}
