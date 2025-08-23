package com.academia.gestion.services;

import com.academia.gestion.entities.Profesor;
import com.academia.gestion.repositories.ProfesorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProfesorService {

    @Autowired
    private ProfesorRepository profesorRepository;

    // Crear un nuevo profesor
    public Profesor crearProfesor(Profesor profesor) {
        return profesorRepository.save(profesor);
    }

    // Obtener todos los profesores
    public List<Profesor> obtenerTodosProfesores() {
        return profesorRepository.findAll();
    }

    // Obtener un profesor por su ID
    public Optional<Profesor> obtenerProfesorPorId(Integer id) {
        return profesorRepository.findById(id);
    }

    // Actualizar un profesor
    public Profesor actualizarProfesor(Integer id, Profesor profesor) {
        profesor.setIdProfesor(id);
        return profesorRepository.save(profesor);
    }

    // Eliminar un profesor
    public void eliminarProfesor(Integer id) {
        profesorRepository.deleteById(id);
    }
}
