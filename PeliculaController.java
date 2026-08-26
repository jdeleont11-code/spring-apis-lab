package com.lab.apis.controller;

import com.lab.apis.model.Pelicula;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/peliculas")
public class PeliculaController {

    private final List<Pelicula> peliculas = new ArrayList<>();

    public PeliculaController() {
        // Inicializados con Género incluido para cumplir la guía
        peliculas.add(new Pelicula(1L, "Inception", "Christopher Nolan", "Ciencia Ficción", 2010));
        peliculas.add(new Pelicula(2L, "The Matrix", "Lana Wachowski", "Acción", 1999));
        peliculas.add(new Pelicula(3L, "Interstellar", "Christopher Nolan", "Drama/Sci-Fi", 2014));
        peliculas.add(new Pelicula(4L, "Pulp Fiction", "Quentin Tarantino", "Crimen", 1994));
        peliculas.add(new Pelicula(5L, "Avatar", "James Cameron", "Aventura", 2009));
    }

    @GetMapping
    public List<Pelicula> obtenerTodos() { return peliculas; }

    @GetMapping("/{id}")
    public ResponseEntity<Pelicula> obtenerPorId(@PathVariable Long id) {
        Optional<Pelicula> p = peliculas.stream().filter(item -> item.getId().equals(id)).findFirst();
        return p.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Pelicula> crear(@RequestBody Pelicula nuevo) {
        peliculas.add(nuevo);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Pelicula> actualizar(@PathVariable Long id, @RequestBody Pelicula datos) {
        for (Pelicula p : peliculas) {
            if (p.getId().equals(id)) {
                p.setTitulo(datos.getTitulo());
                p.setDirector(datos.getDirector());
                p.setGenero(datos.getGenero()); // <-- Agregado
                p.setAnio(datos.getAnio());
                return ResponseEntity.ok(p);
            }
        }
        return ResponseEntity.notFound().build();
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Pelicula> actualizarParcial(@PathVariable Long id, @RequestBody Pelicula datos) {
        for (Pelicula p : peliculas) {
            if (p.getId().equals(id)) {
                if (datos.getTitulo() != null) p.setTitulo(datos.getTitulo());
                if (datos.getDirector() != null) p.setDirector(datos.getDirector());
                if (datos.getGenero() != null) p.setGenero(datos.getGenero()); // <-- Agregado
                if (datos.getAnio() != 0) p.setAnio(datos.getAnio());
                return ResponseEntity.ok(p);
            }
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        return peliculas.removeIf(p -> p.getId().equals(id)) ? 
               ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }
}
