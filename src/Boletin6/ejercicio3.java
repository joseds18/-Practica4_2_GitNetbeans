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
public class ejercicio3 {
       public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] tablaPalabras = new String[100];
        int numeroPalabras = 0;
        
        String palabra;
        do {
            System.out.println("Introduzca una palabra");
            palabra = sc.nextLine();
            if (!palabra.equalsIgnoreCase("fin")) {
                tablaPalabras[numeroPalabras] = palabra;
                numeroPalabras++;
            }
        } while (!palabra.equalsIgnoreCase("fin") && 
                numeroPalabras < tablaPalabras.length);
        System.out.println("La frase es ");
        for (int i = 0; i < numeroPalabras; i++) {
            System.out.print(tablaPalabras[i] + " ");
        }
        System.out.println();
    }
}
