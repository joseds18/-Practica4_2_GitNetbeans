/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Boletin1;

import java.util.Scanner;

/**
 *
 * @author Alumno Tarde
 */
public class ejercicio3 {
    public static void main(String[] args) {
         int año;
         int nacimiento;
         int añoNacimiento;
         
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese el año"); 
        año=sc.nextInt();
        System.out.println("Es el año " + año);
        System.out.println("Ingrese su edad"); 
        nacimiento=sc.nextInt();
        System.out.println("Usted tiene " + nacimiento + " años");
        añoNacimiento=año-nacimiento;
        System.out.println("Usted nacio el año " + añoNacimiento);
        
    }
       
}
