package com.lab.apis.controller;

import com.lab.apis.model.Pedido;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {

    private final List<Pedido> pedidos = new ArrayList<>();

    public PedidoController() {
        // Inicializados con Cliente y Estado para cumplir al 100% con la guía
        pedidos.add(new Pedido(1L, "Rodrigo De León", "Laptop Gamer", 1, 1200.0, "PENDIENTE"));
        pedidos.add(new Pedido(2L, "Alejandro Pérez", "Mouse Inalámbrico", 2, 50.0, "ENVIADO"));
        pedidos.add(new Pedido(3L, "Beatriz Gómez", "Monitor 4K", 1, 350.0, "PENDIENTE"));
        pedidos.add(new Pedido(4L, "Fabián Ruiz", "Teclado Mecánico", 1, 75.0, "ENTREGADO"));
        pedidos.add(new Pedido(5L, "Gabriela Sosa", "Soporte de Monitor", 1, 45.0, "PENDIENTE"));
    }

    @GetMapping
    public List<Pedido> obtenerTodos() { return pedidos; }

    @GetMapping("/{id}")
    public ResponseEntity<Pedido> obtenerPorId(@PathVariable Long id) {
        Optional<Pedido> p = pedidos.stream().filter(item -> item.getId().equals(id)).findFirst();
        return p.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Pedido> crear(@RequestBody Pedido nuevo) {
        pedidos.add(nuevo);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Pedido> actualizar(@PathVariable Long id, @RequestBody Pedido datos) {
        for (Pedido p : pedidos) {
            if (p.getId().equals(id)) {
                p.setCliente(datos.getCliente());
                p.setProducto(datos.getProducto());
                p.setCantidad(datos.getCantidad());
                p.setTotal(datos.getTotal());
                p.setEstado(datos.getEstado());
                return ResponseEntity.ok(p);
            }
        }
        return ResponseEntity.notFound().build();
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Pedido> actualizarParcial(@PathVariable Long id, @RequestBody Pedido datos) {
        for (Pedido p : pedidos) {
            if (p.getId().equals(id)) {
                if (datos.getCliente() != null) p.setCliente(datos.getCliente());
                if (datos.getProducto() != null) p.setProducto(datos.getProducto());
                if (datos.getCantidad() != 0) p.setCantidad(datos.getCantidad());
                if (datos.getTotal() != 0) p.setTotal(datos.getTotal());
                if (datos.getEstado() != null) p.setEstado(datos.getEstado());
                return ResponseEntity.ok(p);
            }
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        return pedidos.removeIf(p -> p.getId().equals(id)) ? 
               ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }
}
