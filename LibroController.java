package com.lab.apis.controller;

import com.lab.apis.model.Libro;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/libros")
public class LibroController {

    private final List<Libro> libros = new ArrayList<>();

    public LibroController() {
        // Inicializados con Género literario incluido
        libros.add(new Libro(1L, "Don Quijote", "Cervantes", "Clásico", 15.99));
        libros.add(new Libro(2L, "Cien Años de Soledad", "García Márquez", "Realismo Mágico", 22.50));
        libros.add(new Libro(3L, "1984", "George Orwell", "Distopía", 12.00));
        libros.add(new Libro(4L, "El Principito", "Saint-Exupéry", "Infantil", 9.99));
        libros.add(new Libro(5L, "Ficciones", "Jorge Luis Borges", "Fantasía", 18.00));
    }

    @GetMapping
    public List<Libro> obtenerTodos() { return libros; }

    @GetMapping("/{id}")
    public ResponseEntity<Libro> obtenerPorId(@PathVariable Long id) {
        Optional<Libro> l = libros.stream().filter(p -> p.getId().equals(id)).findFirst();
        return l.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Libro> crear(@RequestBody Libro nuevo) {
        libros.add(nuevo);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Libro> actualizar(@PathVariable Long id, @RequestBody Libro datos) {
        for (Libro l : libros) {
            if (l.getId().equals(id)) {
                l.setTitulo(datos.getTitulo());
                l.setAutor(datos.getAutor());
                l.setGenero(datos.getGenero()); // <-- Agregado
                l.setPrecio(datos.getPrecio());
                return ResponseEntity.ok(l);
            }
        }
        return ResponseEntity.notFound().build();
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Libro> actualizarParcial(@PathVariable Long id, @RequestBody Libro datos) {
        for (Libro l : libros) {
            if (l.getId().equals(id)) {
                if (datos.getTitulo() != null) l.setTitulo(datos.getTitulo());
                if (datos.getAutor() != null) l.setAutor(datos.getAutor());
                if (datos.getGenero() != null) l.setGenero(datos.getGenero()); // <-- Agregado
                if (datos.getPrecio() != 0) l.setPrecio(datos.getPrecio());
                return ResponseEntity.ok(l);
            }
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        return libros.removeIf(l -> l.getId().equals(id)) ? 
               ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }
}
