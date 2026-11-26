/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


package com.aeroshield.model;

public class Conexion {
    private Dispositivo origen;
    private Dispositivo destino;
    private boolean activa;

    public Conexion(Dispositivo origen, Dispositivo destino) {
        this.origen = origen;
        this.destino = destino;
        this.activa = true;
    }

    public Dispositivo getOrigen() { return origen; }
    public Dispositivo getDestino() { return destino; }
    public boolean isActiva() { return activa; }
    public void setActiva(boolean activa) { this.activa = activa; }
}