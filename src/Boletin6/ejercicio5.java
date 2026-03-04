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
public class ejercicio5 {
   
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduzca su nombre completo");
        String nombre = sc.nextLine();
        System.out.println("Sin vocales: " + quitarVocales(nombre));
    }
    
    public static String quitarVocales(String cadena) {
        String resultado = "";
        for (int i = 0; i < cadena.length(); i++) {
            if (!esVocal(cadena.charAt(i))) {
                resultado += cadena.charAt(i);
            }
        }
        return resultado;
    }
    
    public static boolean esVocal(char c) {
        boolean vocal; 
        c = Character.toUpperCase(c);
         switch (c) {
             case 'A':
             case 'a':
             case 'á':
             case 'e':
             case 'é':
             case 'E':
             case 'i':
             case 'í':
             case 'I':
             case 'o':
             case 'ó':
             case 'O':
             case 'u':
             case 'ú':
             case 'U':
             case 'Á':
             case 'É':
             case 'Í':
             case 'Ó':
             case 'Ú':
                 vocal = true;
                 break;
             default:
                 vocal = false;         
         }
         return vocal;
    }
}
