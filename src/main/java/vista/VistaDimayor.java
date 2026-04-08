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

    public void mostrarListado(List<Equipo> equipos) {
        System.out.println("====================================================================");
        System.out.println("               LISTADO DE EQUIPOS - DIMAYOR 2026                    ");
        System.out.println("====================================================================");
        System.out.printf("%-25s | %-4s | %-4s | %-4s | %-4s | %-7s%n", 
                         "EQUIPO", "PJ", "PG", "PE", "PP", "PUNTOS");
        System.out.println("--------------------------------------------------------------------");

        for (Equipo e : equipos) {
            System.out.printf("%-25s | %2d  | %2d  | %2d  | %2d  | %3d%n",
                    e.getNombre(),
                    e.getPj(),
                    e.getPg(),
                    e.getPe(),
                    e.getPp(),
                    e.getPuntos());
        }

        System.out.println("====================================================================");
    }

    public void mostrarMayorPuntaje(int maxPuntos) {
        System.out.println("\n====================================================================");
        System.out.println("               MAYOR PUNTAJE ALCANZADO: " + maxPuntos + " PUNTOS");
        System.out.println("====================================================================\n");
    }

    public void mostrarEquiposLideres(List<Equipo> lideres) {
        System.out.println("EQUIPOS CON EL MAYOR PUNTAJE:");
        for (Equipo e : lideres) {
            System.out.println("   → " + e.getNombre() + " (" + e.getPuntos() + " puntos)");
        }
        System.out.println("\nTotal de equipos con el máximo puntaje: " + lideres.size());
    }

    public void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }
}