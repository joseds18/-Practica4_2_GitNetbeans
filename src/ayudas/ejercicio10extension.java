/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ayudas;

import java.text.DecimalFormat;
import java.util.Scanner;

/**
 *
 * @author Alumno Tarde
 */
public class ejercicio10extension {
    public static void main(String[] args) {
        Scanner sc= new Scanner (System.in);
        double radio;
        
        System.out.println("Introduzca el radio de la circunferencia en metros");
        radio=sc.nextDouble();
        DecimalFormat formato= new DecimalFormat("#.##");
        
        System.out.println("La longitud de la circunferencia de radio "+ radio + " es de " + formato.format(2*Math.PI*radio)+ " metros");
        System.out.println("Y su area ees de " + formato.format(Math.PI*radio*radio) + " metros");
        
        //*SEGUNDA OPCIÓn 
       // double longitud = 2 * Math.PI * radio;
        
       // double area = Math.PI * Math.pow(radio, 2);
      
       // System.out.println("La longitud de la circunferencia es: " + longitud);
      //  System.out.println("El área de la circunferencia es: " + area); 
      
      //Solución 3
     // System.out.printf("%nLa longitud de la circunferencia de radio "+ radio + " es de %2f");
     // System.out.printf("Y su area es de %.2f %s " , Math.PI * radio*radio " metros");
        
    }
}
