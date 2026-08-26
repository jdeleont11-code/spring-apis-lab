package com.lab.apis.controller;

import com.lab.apis.model.Vehiculo;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/vehiculos")
public class VehiculoController {

    private final List<Vehiculo> vehiculos = new ArrayList<>();

    public VehiculoController() {
        // Inicializados con Precio incluido para cumplir la guía
        vehiculos.add(new Vehiculo(1L, "Toyota", "Corolla", 2022, 22000.0));
        vehiculos.add(new Vehiculo(2L, "Honda", "Civic", 2021, 21500.0));
        vehiculos.add(new Vehiculo(3L, "Ford", "Mustang", 2023, 45000.0));
        vehiculos.add(new Vehiculo(4L, "Nissan", "Sentra", 2020, 18500.0));
        vehiculos.add(new Vehiculo(5L, "Chevrolet", "Onix", 2022, 16000.0));
    }

    @GetMapping
    public List<Vehiculo> obtenerTodos() { return vehiculos; }

    @GetMapping("/{id}")
    public ResponseEntity<Vehiculo> obtenerPorId(@PathVariable Long id) {
        Optional<Vehiculo> v = vehiculos.stream().filter(item -> item.getId().equals(id)).findFirst();
        return v.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Vehiculo> crear(@RequestBody Vehiculo nuevo) {
        vehiculos.add(nuevo);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Vehiculo> actualizar(@PathVariable Long id, @RequestBody Vehiculo datos) {
        for (Vehiculo v : vehiculos) {
            if (v.getId().equals(id)) {
                v.setMarca(datos.getMarca());
                v.setModelo(datos.getModelo());
                v.setAnio(datos.getAnio());
                v.setPrecio(datos.getPrecio()); // <-- Agregado
                return ResponseEntity.ok(v);
            }
        }
        return ResponseEntity.notFound().build();
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Vehiculo> actualizarParcial(@PathVariable Long id, @RequestBody Vehiculo datos) {
        for (Vehiculo v : vehiculos) {
            if (v.getId().equals(id)) {
                if (datos.getMarca() != null) v.setMarca(datos.getMarca());
                if (datos.getModelo() != null) v.setModelo(datos.getModelo());
                if (datos.getAnio() != 0) v.setAnio(datos.getAnio());
                if (datos.getPrecio() != 0) v.setPrecio(datos.getPrecio()); // <-- Agregado
                return ResponseEntity.ok(v);
            }
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        return vehiculos.removeIf(v -> v.getId().equals(id)) ? 
               ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }
}
