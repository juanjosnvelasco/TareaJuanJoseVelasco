/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author juanc
 */

public class Equipo {

    private String nombre;
    private int pg;   // partidos ganados
    private int pe;   // partidos empatados
    private int pp;   // partidos perdidos
    private int pj;   // partidos jugados

    // Constructor con parámetros (sobrecarga)
    public Equipo(String nombre, int pg, int pe, int pp) {
        this.nombre = nombre;
        this.pg = pg;
        this.pe = pe;
        this.pp = pp;
        this.pj = pg + pe + pp;        // detalle importante
    }

    // Sobrecarga de constructor
    public Equipo(String nombre) {
        this(nombre, 0, 0, 0);
    }

    // Calcular puntos
    public int getPuntos() {
        return (pg * 3) + pe;
    }

    // Método para mostrar información (será sobrescrito)
    public void mostrarInfo() {
        System.out.printf("%-25s | PJ: %2d | PG: %2d | PE: %2d | PP: %2d | Puntos: %3d%n",
                nombre, pj, pg, pe, pp, getPuntos());
    }

    // Getters
    public String getNombre() { return nombre; }
    public int getPg() { return pg; }
    public int getPe() { return pe; }
    public int getPp() { return pp; }
    public int getPj() { return pj; }

    @Override
    public String toString() {
        return nombre + " (" + getPuntos() + " pts)";
    }
}