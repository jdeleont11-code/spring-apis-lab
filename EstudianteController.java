package com.lab.apis.controller;

import com.lab.apis.model.Estudiante;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/estudiantes")
public class EstudianteController {

    private final List<Estudiante> estudiantes = new ArrayList<>();

    public EstudianteController() {
        // Inicializados con Apellido ficticio para cumplir la guía
        estudiantes.add(new Estudiante(1L, "Carlos", "Gómez", "Sistemas", 21));
        estudiantes.add(new Estudiante(2L, "Ana", "Martínez", "Industrial", 22));
        estudiantes.add(new Estudiante(3L, "Luis", "Pérez", "Electrónica", 20));
        estudiantes.add(new Estudiante(4L, "Sofía", "Rodríguez", "Sistemas", 23));
        estudiantes.add(new Estudiante(5L, "Diego", "López", "Mecánica", 19));
    }

    @GetMapping
    public List<Estudiante> obtenerTodos() { return estudiantes; }

    @GetMapping("/{id}")
    public ResponseEntity<Estudiante> obtenerPorId(@PathVariable Long id) {
        Optional<Estudiante> e = estudiantes.stream().filter(p -> p.getId().equals(id)).findFirst();
        return e.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Estudiante> crear(@RequestBody Estudiante nuevo) {
        estudiantes.add(nuevo);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Estudiante> actualizar(@PathVariable Long id, @RequestBody Estudiante datos) {
        for (Estudiante e : estudiantes) {
            if (e.getId().equals(id)) {
                e.setNombre(datos.getNombre());
                e.setApellido(datos.getApellido()); // <-- Agregado
                e.setEdad(datos.getEdad());
                e.setCarrera(datos.getCarrera());
                return ResponseEntity.ok(e);
            }
        }
        return ResponseEntity.notFound().build();
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Estudiante> actualizarParcial(@PathVariable Long id, @RequestBody Estudiante datos) {
        for (Estudiante e : estudiantes) {
            if (e.getId().equals(id)) {
                if (datos.getNombre() != null) e.setNombre(datos.getNombre());
                if (datos.getApellido() != null) e.setApellido(datos.getApellido()); // <-- Agregado
                if (datos.getEdad() != 0) e.setEdad(datos.getEdad());
                if (datos.getCarrera() != null) e.setCarrera(datos.getCarrera());
                return ResponseEntity.ok(e);
            }
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        return estudiantes.removeIf(e -> e.getId().equals(id)) ? 
               ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }
}
