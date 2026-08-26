package com.lab.apis.controller;

import com.lab.apis.model.Cliente;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/clientes")
public class ClienteController {

    private final List<Cliente> clientes = new ArrayList<>();

    public ClienteController() {
        // Inicializados con Apellido separado para cumplir la guía
        clientes.add(new Cliente(1L, "Rodrigo", "De León", "rodrigo@mail.com", "555-0101"));
        clientes.add(new Cliente(2L, "Alejandro", "Pérez", "ale@mail.com", "555-0102"));
        clientes.add(new Cliente(3L, "Beatriz", "Gómez", "bea@mail.com", "555-0103"));
        clientes.add(new Cliente(4L, "Fabián", "Ruiz", "fabian@mail.com", "555-0104"));
        clientes.add(new Cliente(5L, "Gabriela", "Sosa", "gaby@mail.com", "555-0105"));
    }

    @GetMapping
    public List<Cliente> obtenerTodos() { return clientes; }

    @GetMapping("/{id}")
    public ResponseEntity<Cliente> obtenerPorId(@PathVariable Long id) {
        Optional<Cliente> c = clientes.stream().filter(item -> item.getId().equals(id)).findFirst();
        return c.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Cliente> crear(@RequestBody Cliente nuevo) {
        clientes.add(nuevo);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Cliente> actualizar(@PathVariable Long id, @RequestBody Cliente datos) {
        for (Cliente c : clientes) {
            if (c.getId().equals(id)) {
                c.setNombre(datos.getNombre());
                c.setApellido(datos.getApellido()); // <-- Agregado
                c.setCorreo(datos.getCorreo());
                c.setTelefono(datos.getTelefono());
                return ResponseEntity.ok(c);
            }
        }
        return ResponseEntity.notFound().build();
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Cliente> actualizarParcial(@PathVariable Long id, @RequestBody Cliente datos) {
        for (Cliente c : clientes) {
            if (c.getId().equals(id)) {
                if (datos.getNombre() != null) c.setNombre(datos.getNombre());
                if (datos.getApellido() != null) c.setApellido(datos.getApellido()); // <-- Agregado
                if (datos.getCorreo() != null) c.setCorreo(datos.getCorreo());
                if (datos.getTelefono() != null) c.setTelefono(datos.getTelefono());
                return ResponseEntity.ok(c);
            }
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        return clientes.removeIf(c -> c.getId().equals(id)) ? 
               ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }
}
