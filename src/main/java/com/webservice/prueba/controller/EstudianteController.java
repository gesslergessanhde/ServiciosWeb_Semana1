package com.webservice.prueba.controller;

import com.webservice.prueba.model.Estudiante;
import com.webservice.prueba.service.EstudianteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/estudiantes")
public class EstudianteController {
    private final EstudianteService estudianteService;
    public EstudianteController(EstudianteService estudianteService) {
        this.estudianteService = estudianteService;
    }

    @PostMapping
    public Estudiante insertar(@RequestBody Estudiante estudiante) {
        return estudianteService.guardar(estudiante);
    }

    @GetMapping
    public List<Estudiante> consultarTodos() {
        return estudianteService.listar();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Estudiante> consultarPorId(@PathVariable Long id) {

        return estudianteService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Estudiante> editar(
            @PathVariable Long id,
            @RequestBody Estudiante estudiante) {

        try {
            return ResponseEntity.ok(
                    estudianteService.actualizar(id, estudiante)
            );
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {

        try {
            estudianteService.eliminar(id);
            return ResponseEntity.noContent().build();

        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }
}
