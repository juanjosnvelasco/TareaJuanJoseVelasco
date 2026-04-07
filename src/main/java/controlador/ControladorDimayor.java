/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

/**
 *
 * @author juanc
 */

import modelo.Equipo;
import modelo.EquipoDimayor;
import vista.VistaDimayor;
import java.util.*;

public class ControladorDimayor {

    private List<Equipo> equipos;
    private VistaDimayor vista;

    public ControladorDimayor() {
        this.equipos = new ArrayList<>();
        this.vista = new VistaDimayor();
        inicializarEquipos();
    }

    private void inicializarEquipos() {
        
        equipos.add(new EquipoDimayor("Atlético Nacional", 12, 3, 2));
        equipos.add(new EquipoDimayor("Deportes Tolima", 10, 5, 2));
        equipos.add(new EquipoDimayor("Junior", 9, 4, 4));
        equipos.add(new EquipoDimayor("Millonarios", 8, 6, 3));
        equipos.add(new EquipoDimayor("Independiente Medellín", 8, 4, 5));
        equipos.add(new EquipoDimayor("América de Cali", 7, 5, 5));
        equipos.add(new EquipoDimayor("Once Caldas", 7, 4, 6));
        equipos.add(new EquipoDimayor("Santa Fe", 6, 7, 4));
        equipos.add(new EquipoDimayor("Deportivo Pasto", 6, 5, 6));
        equipos.add(new EquipoDimayor("Atlético Bucaramanga", 6, 4, 7));

        equipos.add(new EquipoDimayor("Deportivo Pereira", 5, 6, 6));
        equipos.add(new EquipoDimayor("La Equidad", 5, 5, 7));
        equipos.add(new EquipoDimayor("Águilas Doradas", 5, 4, 8));
        equipos.add(new EquipoDimayor("Fortaleza CEIF", 4, 6, 7));
        equipos.add(new EquipoDimayor("Boyacá Chicó", 4, 5, 8));
        equipos.add(new EquipoDimayor("Deportivo Cali", 4, 4, 9));
        equipos.add(new EquipoDimayor("Envigado FC", 3, 6, 8));
        equipos.add(new EquipoDimayor("Alianza FC", 3, 5, 9));
        equipos.add(new EquipoDimayor("Cúcuta Deportivo", 3, 4, 10));
        equipos.add(new EquipoDimayor("Unión Magdalena", 2, 5, 10));
    }

    public void ejecutar() {
        
        vista.mostrarListado(equipos);

        
        int maxPuntos = calcularMayorPuntaje();
        vista.mostrarMayorPuntaje(maxPuntos);

        
        Scanner sc = new Scanner(System.in);
        vista.mostrarMensaje("\nIngrese el nombre del equipo que desea buscar: ");
        String nombreBuscado = sc.nextLine().trim();

        buscarEquipoPorNombre(nombreBuscado);

        
        List<Equipo> lideres = obtenerEquiposConMayorPuntaje(maxPuntos);
        vista.mostrarEquiposLideres(lideres);

        sc.close();
    }

    private int calcularMayorPuntaje() {
        return equipos.stream()
                      .mapToInt(Equipo::getPuntos)
                      .max()
                      .orElse(0);
    }

    private void buscarEquipoPorNombre(String nombre) {
        for (Equipo e : equipos) {
            if (e.getNombre().equalsIgnoreCase(nombre)) {
                System.out.println("\n=== INFORMACIÓN DEL EQUIPO ENCONTRADO ===");
                e.mostrarInfo();
                return;
            }
        }
        System.out.println("\n⚠️  Equipo '" + nombre + "' no encontrado.");
    }

    private List<Equipo> obtenerEquiposConMayorPuntaje(int maxPuntos) {
        List<Equipo> lideres = new ArrayList<>();
        for (Equipo e : equipos) {
            if (e.getPuntos() == maxPuntos) {
                lideres.add(e);
            }
        }
        return lideres;
    }
}