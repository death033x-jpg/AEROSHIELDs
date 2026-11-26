/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.aeroshield.model;

import java.util.ArrayList;
import java.util.List;

public class Dispositivo {
    private String id;
    private String nombre;
    private String tipo;
    private int importancia;
    private String estado; // "Activo", "Sospechoso", "Aislado"
    private int intentosFallidos;
    
    // Lista de adyacencia propia del vértice (conexiones salientes)
    private List<Conexion> conexionesSalientes;

    public Dispositivo(String id, String nombre, String tipo, int importancia) {
        this.id = id;
        this.nombre = nombre;
        this.tipo = tipo;
        this.importancia = importancia;
        this.estado = "Activo";
        this.intentosFallidos = 0;
        this.conexionesSalientes = new ArrayList<>();
    }

    public void agregarConexionSaliente(Conexion conexion) {
        this.conexionesSalientes.add(conexion);
    }

    // Getters y Setters
    public String getId() { return id; }
    public String getNombre() { return nombre; }
    public String getTipo() { return tipo; }
    public int getImportancia() { return importancia; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    public int getIntentosFallidos() { return intentosFallidos; }
    public void incrementarIntentos() { this.intentosFallidos++; }
    public List<Conexion> getConexionesSalientes() { return conexionesSalientes; }

    @Override
    public String toString() {
        return id + " - " + nombre + " [" + estado + "]";
    }
}