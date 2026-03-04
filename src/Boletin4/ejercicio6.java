/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Boletin4;

/**
 *
 * @author josed
 */
public class ejercicio6 {
    public static void main(String[] args) {
        System.out.println(esVocal("a"));
    }
    
//    static boolean esVocal (char c){
//        c = Character.toLowerCase(c);
//
//        // Comprobamos si es una vocal
//        return (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u');
//       
//    }
    public static boolean esVocal(String s) {
        // Verificamos que el String no sea nulo y tenga un solo carácter
        if (s == null || s.length() != 1) {
            return false;
        }

        // Convertimos a minúscula
        s = s.toLowerCase();

        // Comprobamos si el carácter es una vocal
        return (s.equals("a") || s.equals("e") || s.equals("i") || s.equals("o") || s.equals("u"));
    }
}
