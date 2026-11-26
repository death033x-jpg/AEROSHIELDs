/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.aeroshield.gui; // O el paquete principal que estés usando

import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        // Lanza la interfaz gráfica de forma segura en el hilo de Swing
        SwingUtilities.invokeLater(() -> {
            VentanaPrincipal ventana = new VentanaPrincipal();
            ventana.setVisible(true);
        });
    }
}