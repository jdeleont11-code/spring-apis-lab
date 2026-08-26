package com.lab.apis.controller;

import com.lab.apis.model.Producto;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    private final List<Producto> productos = new ArrayList<>();

    public ProductoController() {
        productos.add(new Producto(1L, "Laptop", 1200.0, "Electrónica"));
        productos.add(new Producto(2L, "Mouse", 25.0, "Accesorios"));
        productos.add(new Producto(3L, "Teclado", 75.0, "Accesorios"));
        productos.add(new Producto(4L, "Monitor", 350.0, "Electrónica"));
        productos.add(new Producto(5L, "Silla", 180.0, "Muebles"));
    }

    @GetMapping
    public List<Producto> obtenerTodos() { return productos; }

    @GetMapping("/{id}")
    public ResponseEntity<Producto> obtenerPorId(@PathVariable Long id) {
        Optional<Producto> p = productos.stream().filter(prod -> prod.getId().equals(id)).findFirst();
        return p.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Producto> crear(@RequestBody Producto nuevo) {
        productos.add(nuevo);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Producto> actualizar(@PathVariable Long id, @RequestBody Producto datos) {
        for (Producto p : productos) {
            if (p.getId().equals(id)) {
                p.setNombre(datos.getNombre());
                p.setPrecio(datos.getPrecio());
                p.setCategoria(datos.getCategoria());
                return ResponseEntity.ok(p);
            }
        }
        return ResponseEntity.notFound().build();
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Producto> actualizarParcial(@PathVariable Long id, @RequestBody Producto datos) {
        for (Producto p : productos) {
            if (p.getId().equals(id)) {
                if (datos.getNombre() != null) p.setNombre(datos.getNombre());
                if (datos.getPrecio() != 0) p.setPrecio(datos.getPrecio());
                if (datos.getCategoria() != null) p.setCategoria(datos.getCategoria());
                return ResponseEntity.ok(p);
            }
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        return productos.removeIf(p -> p.getId().equals(id)) ? 
               ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }
}
