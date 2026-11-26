/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.aeroshield.model;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class GrafoRed {
    private List<Dispositivo> dispositivos;
    private final int UMBRAL_ALERTA = 5;

    public GrafoRed() {
        this.dispositivos = new ArrayList<>();
    }

    // Buscar vértice recorriendo el ArrayList
    public Dispositivo buscarDispositivo(String id) {
        for (Dispositivo d : dispositivos) {
            if (d.getId().equalsIgnoreCase(id)) {
                return d;
            }
        }
        return null;
    }

    // Insertar vértice
    public boolean agregarDispositivo(String id, String nombre, String tipo, int importancia) {
        if (buscarDispositivo(id) == null) {
            dispositivos.add(new Dispositivo(id, nombre, tipo, importancia));
            return true;
        }
        return false; // ID duplicado
    }

    // Eliminar vértice y limpiar sus aristas entrantes en los demás nodos
    public boolean eliminarDispositivo(String id) {
        Dispositivo objetivo = buscarDispositivo(id);
        if (objetivo == null) return false;

        for (Dispositivo d : dispositivos) {
            d.getConexionesSalientes().removeIf(con -> con.getDestino().equals(objetivo));
        }
        dispositivos.remove(objetivo);
        return true;
    }

    // Insertar arista dirigida
    public boolean agregarConexion(String idOrigen, String idDestino) {
        Dispositivo origen = buscarDispositivo(idOrigen);
        Dispositivo destino = buscarDispositivo(idDestino);

        if (origen != null && destino != null) {
            for (Conexion c : origen.getConexionesSalientes()) {
                if (c.getDestino().equals(destino)) return false;
            }
            origen.agregarConexionSaliente(new Conexion(origen, destino));
            return true;
        }
        return false;
    }

    // Eliminar arista dirigida
    public boolean eliminarConexion(String idOrigen, String idDestino) {
        Dispositivo origen = buscarDispositivo(idOrigen);
        Dispositivo destino = buscarDispositivo(idDestino);
        if (origen != null && destino != null) {
            return origen.getConexionesSalientes().removeIf(c -> c.getDestino().equals(destino));
        }
        return false;
    }

    // Regla del proyecto: Simular intento fallido y disparar alerta + BFS al llegar al umbral[cite: 1]
    public String registrarIntentoFallido(String id) {
        Dispositivo d = buscarDispositivo(id);
        if (d != null && d.getEstado().equals("Activo")) {
            d.incrementarIntentos();
            if (d.getIntentosFallidos() >= UMBRAL_ALERTA) {
                d.setEstado("Sospechoso");
                List<String> alcanzables = ejecutarBFS(id);
                return "¡ALERTA! El dispositivo " + d.getNombre() + " es SOSPECHOSO. Alcance potencial: " + alcanzables;
            }
            return "Intento registrado en " + d.getId() + ". Acumulados: " + d.getIntentosFallidos() + "/" + UMBRAL_ALERTA;
        }
        return "Dispositivo no encontrado, aislado o ya marcado como sospechoso.";
    }

    // Recorrido BFS (Anchura) usando Queue (LinkedList) y ArrayList de visitados
    public List<String> ejecutarBFS(String idInicio) {
        List<String> resultado = new ArrayList<>();
        Dispositivo inicio = buscarDispositivo(idInicio);
        if (inicio == null || inicio.getEstado().equals("Aislado")) return resultado;

        List<Dispositivo> visitados = new ArrayList<>();
        Queue<Dispositivo> cola = new LinkedList<>();

        cola.add(inicio);
        visitados.add(inicio);

        while (!cola.isEmpty()) {
            Dispositivo actual = cola.poll();
            resultado.add(actual.getId() + " (" + actual.getNombre() + ")");

            for (Conexion con : actual.getConexionesSalientes()) {
                Dispositivo vecino = con.getDestino();
                if (con.isActiva() && !vecino.getEstado().equals("Aislado") && !visitados.contains(vecino)) {
                    visitados.add(vecino);
                    cola.add(vecino);
                }
            }
        }
        return resultado;
    }

    // Recorrido DFS (Profundidad) usando Recursión y ArrayList de visitados
    public List<String> ejecutarDFS(String idInicio) {
        List<String> resultado = new ArrayList<>();
        Dispositivo inicio = buscarDispositivo(idInicio);
        if (inicio == null || inicio.getEstado().equals("Aislado")) return resultado;

        List<Dispositivo> visitados = new ArrayList<>();
        dfsRecursivo(inicio, visitados, resultado);
        return resultado;
    }

    private void dfsRecursivo(Dispositivo actual, List<Dispositivo> visitados, List<String> resultado) {
        visitados.add(actual);
        resultado.add(actual.getId() + " (" + actual.getNombre() + ")");

        for (Conexion con : actual.getConexionesSalientes()) {
            Dispositivo vecino = con.getDestino();
            if (con.isActiva() && !vecino.getEstado().equals("Aislado") && !visitados.contains(vecino)) {
                dfsRecursivo(vecino, visitados, resultado);
            }
        }
    }

    public List<Dispositivo> getDispositivos() {
        return dispositivos;
    }
}