/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;

/**
 *
 * @author juanc
 */

import modelo.Equipo;
import java.util.List;

public class VistaDimayor {

    // Muestra el listado completo de todos los equipos
    public void mostrarListado(List<Equipo> equipos) {
        System.out.println("╔════════════════════════════════════════════════════════════════════════════╗");
        System.out.println("║                  LISTADO DE EQUIPOS - DIMAYOR 2026                          ║");
        System.out.println("╚════════════════════════════════════════════════════════════════════════════╝\n");

        for (Equipo equipo : equipos) {
            equipo.mostrarInfo();
        }
    }

    // Muestra el mayor puntaje alcanzado
    public void mostrarMayorPuntaje(int maxPuntos) {
        System.out.println("╔════════════════════════════════════════════════════════════════════════════╗");
        System.out.println("║                 MAYOR PUNTAJE ALCANZADO: " + maxPuntos + " PUNTOS                  ║");
        System.out.println("╚════════════════════════════════════════════════════════════════════════════╝\n");
    }

    // Muestra los equipos que tienen el mayor puntaje (puede haber empate)
    public void mostrarEquiposLideres(List<Equipo> lideres) {
        System.out.println("EQUIPOS CON EL MAYOR PUNTAJE:");
        for (Equipo e : lideres) {
            System.out.println("   → " + e.getNombre() + " (" + e.getPuntos() + " puntos)");
        }
        System.out.println("\nTotal de equipos con el máximo puntaje: " + lideres.size());
    }

    // Mensaje genérico
    public void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }
}