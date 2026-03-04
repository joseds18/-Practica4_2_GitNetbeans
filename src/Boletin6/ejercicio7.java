/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Boletin6;

/**
 *
 * @author josed
 */
public class ejercicio7 {
    public static void main(String[] args) {
        String cadena = "El hijo de la mujer de mi primo se ha ido de vacaciones este finde";
        System.out.println(contarApariciones(cadena, " de "));
        
    }
    
    public static int contarApariciones(String cadena, String subcadena) {
        int cuenta = 0;
        int posicion = 0;
        int indice;
        do {
            indice = cadena.indexOf(subcadena, posicion);
            if (indice >= 0) {
                cuenta++;
                posicion = indice + 1;
            }
        } while (indice >= 0);
        return cuenta;
    }
}
