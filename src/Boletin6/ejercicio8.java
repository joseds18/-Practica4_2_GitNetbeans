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
public class ejercicio8 {
//     public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        System.out.println("Introduzca una frase");
//        String frase = sc.nextLine();
//        if (esPalindroma(frase)) {
//            System.out.println("La frase es palíndroma");
//        } else {
//            System.out.println("La frase no es palíndroma");
//        }
//    }
//    
//    public static boolean esPalindroma(String cadena) {
//        String sinEspacios = "";
//        for (int i = 0; i < cadena.length(); i++) {
//            char c = cadena.charAt(i);
//            if (!Character.isWhitespace(c)) {
//                sinEspacios += c;
//            }
//        }
//        sinEspacios = sinEspacios.toLowerCase();
//        String invertida = invertir(sinEspacios);
//         return sinEspacios.equals(invertida);
//    }
//    
//    public static String invertir(String cadena) {
//        String resultado = "";
//        for (int i = cadena.length() -1; i >= 0; i--) {
//            resultado += cadena.charAt(i);
//        }
//        return resultado;
//    }
    
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Introduzca una frase");
        String frase=sc.nextLine();
        if(esPalindroma(frase)){
            System.out.println("La frase introducida es palindromo");
        }else{
            System.out.println("La frase introducida no es palindromo");
        }
        
        
    }

    public static boolean esPalindroma(String cadena){
        String sinEspacios="";
        for (int i=0; i<cadena.length();i++){
            char c=cadena.charAt(i);
            if(Character.isWhitespace(c)){
                sinEspacios+=c;
            }
        }
        sinEspacios=sinEspacios.toLowerCase();
        String invertida = invertir(sinEspacios);
        return sinEspacios.equals(invertida);
    }
    
    public static String invertir(String cadena) {
        String resultado = "";
        for (int i = cadena.length() -1; i >= 0; i--) {
            resultado += cadena.charAt(i);
        }
        return resultado;
    }
}
