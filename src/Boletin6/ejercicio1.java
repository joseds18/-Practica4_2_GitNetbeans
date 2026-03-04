/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Boletin6;

import java.util.Scanner;

/**
 *
 * @author josed
 */
public class ejercicio1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduzca una cadena");
        String palabra1 = sc.nextLine();
        System.out.println("Introduzca otra");
        String palabra2 = sc.nextLine();
        if ( palabra1.length() < palabra2.length() ) {
            System.out.println("La palabra " + palabra1 + " es la más corta");
        } else if (palabra1.length() > palabra2.length()) {
            System.out.println("La palabra " + palabra2 +  " es la más corta");
        } else {
            System.out.println("Son iguales de largas");
        }
        
    }
}
