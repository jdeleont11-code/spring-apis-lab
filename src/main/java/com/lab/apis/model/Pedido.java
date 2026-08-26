package com.lab.apis.model;

public class Pedido {
    private Long id;
    private String cliente; // <-- Agregado
    private String producto;
    private int cantidad;
    private double total;
    private String estado; // <-- Agregado

    public Pedido() {}
    
    public Pedido(Long id, String cliente, String producto, int cantidad, double total, String estado) {
        this.id = id;
        this.cliente = cliente;
        this.producto = producto;
        this.cantidad = cantidad;
        this.total = total;
        this.estado = estado;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getCliente() { return cliente; } // <-- Agregado
    public void setCliente(String cliente) { this.cliente = cliente; } // <-- Agregado
    public String getProducto() { return producto; }
    public void setProducto(String producto) { this.producto = producto; }
    public int getCantidad() { return cantidad; }
    public void setCantidad(int cantidad) { this.cantidad = cantidad; }
    public double getTotal() { return total; }
    public void setTotal(double total) { this.total = total; }
    public String getEstado() { return estado; } // <-- Agregado
    public void setEstado(String estado) { this.estado = estado; } // <-- Agregado
}
