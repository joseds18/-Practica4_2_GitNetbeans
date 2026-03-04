/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ayudas;

import Boletin1.*;
import java.util.Scanner;

/**
 *
 * @author Alumno Tarde
 */
public class ejercicio7extension {
    public static void main(String[] args) {
        double kiloPeras,kiloManzanas;
        double peras,manzanas,precioTotal;
        peras=1.95;
        manzanas=2.35;
        Scanner sc= new Scanner(System.in);
        System.out.println("Introduzca cuantos kilos quiere de manzanas");
        kiloManzanas=sc.nextDouble();
        System.out.println("Introduzca cuantos kilos quiere de peras");
        kiloPeras=sc.nextDouble();
        
        precioTotal=((kiloPeras*peras)+(kiloManzanas*manzanas));
        
        System.out.println("Tiene que pagar " + precioTotal);
        
        
    }
}
