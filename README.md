# AeroShield 🛡️✈️

Simulación de una red aeroportuaria con **grafos dirigidos** en Java. Proyecto de la UTP para la asignatura de **Estructuras de Datos**.

## Descripción

La aplicación modela los dispositivos de un aeropuerto (vértices) y sus conexiones (aristas dirigidas), y permite administrarlos desde una interfaz gráfica. Incluye detección de dispositivos sospechosos para aislarlos de la red.

## Funcionalidades

- Registrar y eliminar dispositivos (ID, nombre, tipo e importancia).
- Crear y eliminar conexiones dirigidas entre dispositivos.
- Recorridos de la red.
- Seguimiento de intentos fallidos y cambio de estado del dispositivo: Activo, Sospechoso o Aislado.
- Consola de eventos con los resultados de cada operación.

## Tecnologías

- Java
- Swing (interfaz gráfica)
- Maven
- Apache NetBeans

## Estructura del proyecto

- `gui/`: interfaz gráfica (`Main`, `VentanaPrincipal`)
- `model/`: lógica del grafo (`GrafoRed`, `Dispositivo`, `Conexion`)

## Cómo ejecutarlo

1. Clona el repositorio.
2. Ábrelo en NetBeans (o cualquier IDE con soporte Maven).
3. Ejecuta la clase `Main`.

## Autor

**Alejandro M** · Estudiante de la UTP
[GitHub](https://github.com/death033x-jpg)
