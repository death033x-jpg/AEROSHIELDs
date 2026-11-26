/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.aeroshield.gui;

import com.aeroshield.model.Dispositivo;
import com.aeroshield.model.GrafoRed;
import javax.swing.*;
import java.awt.*;
import java.util.List;

public class VentanaPrincipal extends JFrame {
    private GrafoRed grafo;
    
    private JTextField txtId, txtNombre, txtTipo, txtImportancia;
    private JTextField txtOrigen, txtDestino;
    private JTextField txtIdAccion; 
    private JTextArea txtAreaResultado;
    
    public VentanaPrincipal() {
        grafo = new GrafoRed();
        
        setTitle("AeroShield CyberSecurity - Simulación de Red Aeroportuaria");
        setSize(850, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        initUI();
        cargarRedEjemplo(); // Carga la topología descrita en el documento del proyecto[cite: 1]
    }
    
    private void initUI() {
        setLayout(new BorderLayout(10, 10));
        
        JPanel panelSuperior = new JPanel(new GridLayout(2, 1, 5, 5));
        
        // Panel Dispositivos
        JPanel panelDisp = new JPanel(new FlowLayout());
        panelDisp.setBorder(BorderFactory.createTitledBorder("1. Registrar Dispositivo (Vértice)"));
        txtId = new JTextField(5);
        txtNombre = new JTextField(10);
        txtTipo = new JTextField(8);
        txtImportancia = new JTextField(3);
        JButton btnAddDisp = new JButton("Agregar Dispositivo");
        
        panelDisp.add(new JLabel("ID:")); panelDisp.add(txtId);
        panelDisp.add(new JLabel("Nombre:")); panelDisp.add(txtNombre);
        panelDisp.add(new JLabel("Tipo:")); panelDisp.add(txtTipo);
        panelDisp.add(new JLabel("Imp(0-100):")); panelDisp.add(txtImportancia);
        panelDisp.add(btnAddDisp);
        
        // Panel Conexiones
        JPanel panelCon = new JPanel(new FlowLayout());
        panelCon.setBorder(BorderFactory.createTitledBorder("2. Crear Conexión Dirigida (Arista)"));
        txtOrigen = new JTextField(5);
        txtDestino = new JTextField(5);
        JButton btnAddCon = new JButton("Conectar (Origen -> Destino)");
        
        panelCon.add(new JLabel("Origen ID:")); panelCon.add(txtOrigen);
        panelCon.add(new JLabel("Destino ID:")); panelCon.add(txtDestino);
        panelCon.add(btnAddCon);
        
        panelSuperior.add(panelDisp);
        panelSuperior.add(panelCon);
        add(panelSuperior, BorderLayout.NORTH);
        
        // Panel Central (Consola)
        txtAreaResultado = new JTextArea();
        txtAreaResultado.setEditable(false);
        txtAreaResultado.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scrollPane = new JScrollPane(txtAreaResultado);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Consola de Eventos y Resultados de la Red"));
        add(scrollPane, BorderLayout.CENTER);
        
        // Panel Inferior (Acciones y Recorridos)
        JPanel panelInferior = new JPanel(new FlowLayout());
        panelInferior.setBorder(BorderFactory.createTitledBorder("3. Operaciones, Recorridos y Ciberseguridad"));
        
        txtIdAccion = new JTextField(5);
        JButton btnBfs = new JButton("Ejecutar BFS");
        JButton btnDfs = new JButton("Ejecutar DFS");
        JButton btnAlerta = new JButton("Simular Intento Fallido (+5 = Alerta)");
        JButton btnAislar = new JButton("Aislar Nodo");
        
        panelInferior.add(new JLabel("ID Nodo Base:")); panelInferior.add(txtIdAccion);
        panelInferior.add(btnBfs);
        panelInferior.add(btnDfs);
        panelInferior.add(btnAlerta);
        panelInferior.add(btnAislar);
        
        add(panelInferior, BorderLayout.SOUTH);
        
        // Listeners
        btnAddDisp.addActionListener(e -> {
            try {
                String id = txtId.getText().trim().toUpperCase();
                String nombre = txtNombre.getText().trim();
                String tipo = txtTipo.getText().trim();
                int imp = Integer.parseInt(txtImportancia.getText().trim());
                
                if(!id.isEmpty()) {
                    boolean creado = grafo.agregarDispositivo(id, nombre, tipo, imp);
                    if(creado) {
                        txtAreaResultado.append("ÉXITO Dispositivo agregado: " + id + " - " + nombre + "\n");
                        limpiarCamposDisp();
                    } else {
                        JOptionPane.showMessageDialog(this, "El ID del dispositivo ya existe.", "Error", JOptionPane.WARNING_MESSAGE);
                    }
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Por favor verifique los campos numéricos o vacíos.", "Error de entrada", JOptionPane.ERROR_MESSAGE);
            }
        });
        
        btnAddCon.addActionListener(e -> {
            String orig = txtOrigen.getText().trim().toUpperCase();
            String dest = txtDestino.getText().trim().toUpperCase();
            if(!orig.isEmpty() && !dest.isEmpty()) {
                boolean conectado = grafo.agregarConexion(orig, dest);
                if(conectado) {
                    txtAreaResultado.append("ÉXITO Conexión dirigida creada: " + orig + " -> " + dest + "\n");
                } else {
                    txtAreaResultado.append("AVISO No se pudo crear la conexión (verifique que existan ambos nodos o que no esté duplicada).\n");
                }
                txtOrigen.setText("");
                txtDestino.setText("");
            }
        });
        
        btnBfs.addActionListener(e -> {
            String id = txtIdAccion.getText().trim().toUpperCase();
            List<String> res = grafo.ejecutarBFS(id);
            txtAreaResultado.append("-> Recorrido BFS (Anchura) desde [" + id + "]: " + res + "\n");
        });
        
        btnDfs.addActionListener(e -> {
            String id = txtIdAccion.getText().trim().toUpperCase();
            List<String> res = grafo.ejecutarDFS(id);
            txtAreaResultado.append("-> Recorrido DFS (Profundidad) desde [" + id + "]: " + res + "\n");
        });
        
        btnAlerta.addActionListener(e -> {
            String id = txtIdAccion.getText().trim().toUpperCase();
            String mensaje = grafo.registrarIntentoFallido(id);
            txtAreaResultado.append(" [SEGURIDAD] " + mensaje + "\n");
        });
        
        btnAislar.addActionListener(e -> {
            String id = txtIdAccion.getText().trim().toUpperCase();
            Dispositivo d = grafo.buscarDispositivo(id);
            if(d != null) {
                d.setEstado("Aislado");
                txtAreaResultado.append(" [AISLAMIENTO] Dispositivo " + id + " marcado como AISLADO lógicamente de la red.\n");
            } else {
                txtAreaResultado.append("[ERROR] Dispositivo " + id + " no encontrado.\n");
            }
        });
    }
    
    private void cargarRedEjemplo() {
        grafo.agregarDispositivo("A", "Servidor de vuelos", "Servidor", 90);
        grafo.agregarDispositivo("B", "Terminal de facturación", "Terminal", 70);
        grafo.agregarDispositivo("C", "PC administrativa", "PC", 50);
        grafo.agregarDispositivo("D", "Servidor de equipajes", "Servidor", 80);
        grafo.agregarDispositivo("E", "Cámara IP", "Cámara", 40);
        grafo.agregarDispositivo("F", "Estación de monitoreo", "Estación", 85);
        
        grafo.agregarConexion("B", "A");
        grafo.agregarConexion("B", "C");
        grafo.agregarConexion("C", "D");
        grafo.agregarConexion("E", "F");
        grafo.agregarConexion("F", "A");
        
        txtAreaResultado.setText("=== RED AEROPORTUARIA SIMULADA CARGADA EXITOSAMENTE ===\n" +
                                 "Nodos predeterminados: A, B, C, D, E, F\n" +
                                 "Conexiones: B->A, B->C, C->D, E->F, F->A[cite: 1]\n" +
                                 "Prueba escribiendo una letra (ej: B) en 'ID Nodo Base' y presiona BFS, DFS o simula intentos fallidos.\n\n");
    }
    
    private void limpiarCamposDisp() {
        txtId.setText("");
        txtNombre.setText("");
        txtTipo.setText("");
        txtImportancia.setText("");
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new VentanaPrincipal().setVisible(true);
        });
    }
}