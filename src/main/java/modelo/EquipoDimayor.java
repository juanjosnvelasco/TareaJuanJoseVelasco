/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author juanc
 */

public class EquipoDimayor extends Equipo {

    public EquipoDimayor(String nombre, int pg, int pe, int pp) {
        super(nombre, pg, pe, pp);
    }

    public EquipoDimayor(String nombre) {
        super(nombre);
    }

    // Versión limpia sin caracteres especiales
    @Override
    public void mostrarInfo() {
        System.out.println("--------------------------------------------------------------------");
        super.mostrarInfo();
        System.out.println("--------------------------------------------------------------------");
    }
}