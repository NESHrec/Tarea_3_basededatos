package com.academia.gestion.services;

import com.academia.gestion.entities.Curso;
import com.academia.gestion.repositories.CursoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CursoService {

    @Autowired
    private CursoRepository cursoRepository;

    // Crear un nuevo curso
    public Curso crearCurso(Curso curso) {
        return cursoRepository.save(curso);
    }

    // Obtener todos los cursos
    public List<Curso> obtenerTodosCursos() {
        return cursoRepository.findAll();
    }

    // Obtener un curso por su ID
    public Optional<Curso> obtenerCursoPorId(Integer id) {
        return cursoRepository.findById(id);
    }

    // Actualizar un curso
    public Curso actualizarCurso(Integer id, Curso curso) {
        curso.setIdCurso(id);
        return cursoRepository.save(curso);
    }

    // Eliminar un curso
    public void eliminarCurso(Integer id) {
        cursoRepository.deleteById(id);
    }
}
