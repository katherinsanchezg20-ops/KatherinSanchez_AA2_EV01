package com.sgedc.modelo;

import java.time.LocalDate;

/** Entidad que representa un jugador. */
public class Jugador {
    private int id;
    private String documento;
    private String nombres;
    private String apellidos;
    private LocalDate fechaNacimiento;
    private String categoria;

    public Jugador(int id, String documento, String nombres, String apellidos,
                   LocalDate fechaNacimiento, String categoria) {
        this.id = id;
        this.documento = documento;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.fechaNacimiento = fechaNacimiento;
        this.categoria = categoria;
    }

    public int getId() { return id; }
    public String getDocumento() { return documento; }
    public String getNombres() { return nombres; }
    public String getApellidos() { return apellidos; }
    public LocalDate getFechaNacimiento() { return fechaNacimiento; }
    public String getCategoria() { return categoria; }

    @Override
    public String toString() {
        return id + " | " + documento + " | " + nombres + " " + apellidos
                + " | " + fechaNacimiento + " | " + categoria;
    }
}
