package com.webservice.prueba.service;

import com.webservice.prueba.model.Estudiante;
import com.webservice.prueba.repository.EstudianteRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EstudianteService {
    private final EstudianteRepository estudianteRepository;

    public EstudianteService(EstudianteRepository estudianteRepository) {
        this.estudianteRepository = estudianteRepository;
    }

    public Estudiante guardar (Estudiante estudiante) {
        return estudianteRepository.save(estudiante);
    }

    public List<Estudiante> listar() {
        return estudianteRepository.findAll();
    }

    public Optional<Estudiante> buscarPorId(Long id) {
        return estudianteRepository.findById(id);
    }

    public Estudiante actualizar(Long id, Estudiante estudiante) {
        Estudiante estudianteExistente =
                estudianteRepository.findById(id)
                        .orElseThrow(() -> new RuntimeException("Estudiante no encontrado"));

        estudianteExistente.setNombre(estudiante.getNombre());
        estudianteExistente.setApellido(estudiante.getApellido());
        estudianteExistente.setCarrera(estudiante.getCarrera());

        return estudianteRepository.save(estudianteExistente);
    }

    public void eliminar(Long id) {
        estudianteRepository.deleteById(id);
    }
}
