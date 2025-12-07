package org.example.modelo;

public class TipoCafeAromas {
    private int id;
    private String nombre;
    private int cantidadIngredientes;
    private double precio;

    public TipoCafeAromas() {
    }

    public TipoCafeAromas(String nombre, int cantidadIngredientes, double precio) {
        this.nombre = nombre;
        this.cantidadIngredientes = cantidadIngredientes;
        this.precio = precio;
    }

    public TipoCafeAromas(int id, String nombre, int cantidadIngredientes, double precio) {
        this.id = id;
        this.nombre = nombre;
        this.cantidadIngredientes = cantidadIngredientes;
        this.precio = precio;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public int getCantidadIngredientes() { return cantidadIngredientes; }
    public void setCantidadIngredientes(int cantidadIngredientes) { this.cantidadIngredientes = cantidadIngredientes; }
    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }
}