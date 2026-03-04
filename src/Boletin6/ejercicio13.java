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
public class ejercicio13 {
     public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        System.out.println("Introduzca una cadena");
//        String cadena = sc.nextLine();
//            int veces[]=new int['z'-'A'+1];
//            for (int i=0;i<cadena.length();i++){
//            char c=cadena.charAt(i);
//            int indice = c -'A';
//            if (indice>=0 && indice<veces.length){
//                veces[indice]++;
//            }
//            }
//            for (char c = 'A'; c <='z';c++){
//                int indice= c -'A';
//                if(veces[indice]>0){
//                    System.out.println(c+": " +veces[indice]+ " veces");
//                }
//            }
            System.out.println(repeticion("Hola que tal como estas"));
    }
     static String repeticion(String cadena){
     int [] repeticion= new int ['z'-'A'+1];
        for (int i=0;i<cadena.length();i++){
            char c=cadena.charAt(i);
            int indice =c-'A';
            if(indice>=0 && indice<repeticion.length){
                repeticion[indice]++;
            }
        }
        for (char c ='A';c<='z';c++){
            int indice= c -'A';
                if(repeticion[indice]>0){
                    System.out.println(c+": " +repeticion[indice]+ " veces");
                }
        
        }
            
        return cadena="";}
    
}  

