package com.lab.apis.model;

public class Tarea {
    private Long id;
    private String titulo;
    private String descripcion;
    private String prioridad; // <-- Agregado
    private boolean completada;

    public Tarea() {}
    
    public Tarea(Long id, String titulo, String descripcion, String prioridad, boolean completada) {
        this.id = id;
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.prioridad = prioridad;
        this.completada = completada;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public String getPrioridad() { return prioridad; } // <-- Agregado
    public void setPrioridad(String prioridad) { this.prioridad = prioridad; } // <-- Agregado
    public boolean isCompletada() { return completada; }
    public void setCompletada(boolean completada) { this.completada = completada; }
}
