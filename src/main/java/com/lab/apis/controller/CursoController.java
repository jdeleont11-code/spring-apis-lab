package com.lab.apis.controller;

import com.lab.apis.model.Curso;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/cursos")
public class CursoController {

    private final List<Curso> cursos = new ArrayList<>();

    public CursoController() {
        // Inicializados con los atributos de la guía actual
        cursos.add(new Curso(1L, "Programación Java", "Aprende POO y estructuras básicas", 5, "Virtual"));
        cursos.add(new Curso(2L, "Bases de Datos", "Diseño relacional y consultas SQL", 4, "Presencial"));
        cursos.add(new Curso(3L, "Desarrollo Web", "HTML, CSS y frameworks modernos", 4, "Virtual"));
        cursos.add(new Curso(4L, "Ingeniería de Software", "Ciclos de vida y metodologías ágiles", 5, "Presencial"));
        cursos.add(new Curso(5L, "Sistemas Operativos", "Gestión de memoria y procesos", 4, "Presencial"));
    }

    @GetMapping
    public List<Curso> obtenerTodos() { return cursos; }

    @GetMapping("/{id}")
    public ResponseEntity<Curso> obtenerPorId(@PathVariable Long id) {
        Optional<Curso> c = cursos.stream().filter(item -> item.getId().equals(id)).findFirst();
        return c.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Curso> crear(@RequestBody Curso nuevo) {
        cursos.add(nuevo);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Curso> actualizar(@PathVariable Long id, @RequestBody Curso datos) {
        for (Curso c : cursos) {
            if (c.getId().equals(id)) {
                c.setNombre(datos.getNombre());
                c.setDescripcion(datos.getDescripcion());
                c.setCreditos(datos.getCreditos());
                c.setModalidad(datos.getModalidad());
                return ResponseEntity.ok(c);
            }
        }
        return ResponseEntity.notFound().build();
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Curso> actualizarParcial(@PathVariable Long id, @RequestBody Curso datos) {
        for (Curso c : cursos) {
            if (c.getId().equals(id)) {
                if (datos.getNombre() != null) c.setNombre(datos.getNombre());
                if (datos.getDescripcion() != null) c.setDescripcion(datos.getDescripcion());
                if (datos.getCreditos() != 0) c.setCreditos(datos.getCreditos());
                if (datos.getModalidad() != null) c.setModalidad(datos.getModalidad());
                return ResponseEntity.ok(c);
            }
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        return cursos.removeIf(c -> c.getId().equals(id)) ? 
               ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }
}

