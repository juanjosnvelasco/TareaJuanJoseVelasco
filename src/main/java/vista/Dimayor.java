/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package vista;

/**
 *
 * @author juanc
 */



import controlador.ControladorDimayor;   // ← Cambiado aquí

public class Dimayor {

    public static void main(String[] args) {
        
        System.out.println("Iniciando sistema DIMAYOR...\n");
        
        ControladorDimayor controlador = new ControladorDimayor();   // ← Cambiado aquí
        controlador.ejecutar();
    }
}