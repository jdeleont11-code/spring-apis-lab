package com.lab.apis.controller;

import com.lab.apis.model.Tarea;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/tareas")
public class TareaController {

    private final List<Tarea> tareas = new ArrayList<>();

    public TareaController() {
        // Inicializados con Prioridad incluida para cumplir la guía
        tareas.add(new Tarea(1L, "Estudiar Spring", "Repasar conceptos de API REST", "Alta", false));
        tareas.add(new Tarea(2L, "Comprar despensa", "Leche, huevos, pan", "Baja", true));
        tareas.add(new Tarea(3L, "Hacer ejercicio", "30 min de cardio", "Media", false));
        tareas.add(new Tarea(4L, "Lavar el carro", "Llevar al carwash", "Baja", true));
        tareas.add(new Tarea(5L, "Leer libro", "Leer 10 páginas de 1984", "Media", false));
    }

    @GetMapping
    public List<Tarea> obtenerTodos() { return tareas; }

    @GetMapping("/{id}")
    public ResponseEntity<Tarea> obtenerPorId(@PathVariable Long id) {
        Optional<Tarea> t = tareas.stream().filter(item -> item.getId().equals(id)).findFirst();
        return t.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Tarea> crear(@RequestBody Tarea nuevo) {
        tareas.add(nuevo);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Tarea> actualizar(@PathVariable Long id, @RequestBody Tarea datos) {
        for (Tarea t : tareas) {
            if (t.getId().equals(id)) {
                t.setTitulo(datos.getTitulo());
                t.setDescripcion(datos.getDescripcion());
                t.setPrioridad(datos.getPrioridad()); // <-- Agregado
                t.setCompletada(datos.isCompletada());
                return ResponseEntity.ok(t);
            }
        }
        return ResponseEntity.notFound().build();
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Tarea> actualizarParcial(@PathVariable Long id, @RequestBody Tarea datos) {
        for (Tarea t : tareas) {
            if (t.getId().equals(id)) {
                if (datos.getTitulo() != null) t.setTitulo(datos.getTitulo());
                if (datos.getDescripcion() != null) t.setDescripcion(datos.getDescripcion());
                if (datos.getPrioridad() != null) t.setPrioridad(datos.getPrioridad()); // <-- Agregado
                // Como completada es booleano, mapeamos el cambio directo si viene en el JSON
                t.setCompletada(datos.isCompletada());
                return ResponseEntity.ok(t);
            }
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        return tareas.removeIf(t -> t.getId().equals(id)) ? 
               ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }
}
