package com.lab.apis.controller;

import com.lab.apis.model.Empleado;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/empleados")
public class EmpleadoController {

    private final List<Empleado> empleados = new ArrayList<>();

    public EmpleadoController() {
        // Inicializados con Departamento incluido para cumplir la guía
        empleados.add(new Empleado(1L, "Juan Arriola", "Desarrollador", 2500.0, "TI"));
        empleados.add(new Empleado(2L, "María Sosa", "Diseñadora", 2000.0, "Marketing"));
        empleados.add(new Empleado(3L, "Pedro Infante", "Gerente", 4000.0, "Administración"));
        empleados.add(new Empleado(4L, "Lucía Méndez", "QA Engineer", 2200.0, "TI"));
        empleados.add(new Empleado(5L, "Roberto Gómez", "Soporte", 1500.0, "Soporte Técnico"));
    }

    @GetMapping
    public List<Empleado> obtenerTodos() { return empleados; }

    @GetMapping("/{id}")
    public ResponseEntity<Empleado> obtenerPorId(@PathVariable Long id) {
        Optional<Empleado> emp = empleados.stream().filter(e -> e.getId().equals(id)).findFirst();
        return emp.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Empleado> crear(@RequestBody Empleado nuevo) {
        empleados.add(nuevo);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Empleado> actualizar(@PathVariable Long id, @RequestBody Empleado datos) {
        for (Empleado e : empleados) {
            if (e.getId().equals(id)) {
                e.setNombre(datos.getNombre());
                e.setPuesto(datos.getPuesto());
                e.setSalario(datos.getSalario());
                e.setDepartamento(datos.getDepartamento()); // <-- Agregado
                return ResponseEntity.ok(e);
            }
        }
        return ResponseEntity.notFound().build();
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Empleado> actualizarParcial(@PathVariable Long id, @RequestBody Empleado datos) {
        for (Empleado e : empleados) {
            if (e.getId().equals(id)) {
                if (datos.getNombre() != null) e.setNombre(datos.getNombre());
                if (datos.getPuesto() != null) e.setPuesto(datos.getPuesto());
                if (datos.getSalario() != 0) e.setSalario(datos.getSalario());
                if (datos.getDepartamento() != null) e.setDepartamento(datos.getDepartamento()); // <-- Agregado
                return ResponseEntity.ok(e);
            }
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        return empleados.removeIf(e -> e.getId().equals(id)) ? 
               ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }
}
