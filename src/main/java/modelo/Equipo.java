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
    private int pg;   
    private int pe;   
    private int pp;   
    private int pj;   

    
    public Equipo(String nombre, int pg, int pe, int pp) {
        this.nombre = nombre;
        this.pg = pg;
        this.pe = pe;
        this.pp = pp;
        this.pj = pg + pe + pp;   
    }

    
    public Equipo(String nombre) {
        this(nombre, 0, 0, 0);
    }

    
    public int getPuntos() {
        return (pg * 3) + pe;
    }

    
    public void mostrarInfo() {
        System.out.printf("%-25s | PJ: %2d | PG: %2d | PE: %2d | PP: %2d | Puntos: %3d%n",
                nombre, pj, pg, pe, pp, getPuntos());
    }

    
    public String getNombre() {
        return nombre;
    }

    public int getPg() {
        return pg;
    }

    public int getPe() {
        return pe;
    }

    public int getPp() {
        return pp;
    }

    public int getPj() {
        return pj;
    }

    @Override
    public String toString() {
        return nombre + " (" + getPuntos() + " pts)";
    }
}