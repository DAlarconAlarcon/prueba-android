package com.example.taskmaster;

public class Tarea {
    private String nombre;
    private String descripcion;
    private String categoria;

    public Tarea(String nombre, String fecha) {
        this.nombre = nombre;
        this.descripcion = fecha;
    }

    public Tarea() {}

    public String getNombre() { return nombre; }
    public String getDescripcion() { return descripcion; }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
}
