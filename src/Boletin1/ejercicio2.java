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
public class ejercicio2 {
    public static void main(String[] args) {
        System.out.println("Introduzca su edad");
        int numero;
        Scanner sc = new Scanner(System.in);
        numero= sc.nextInt();
        System.out.println("Tienes " + numero + " años");
       
        System.out.println("El año que viene tendras "+ (numero +1));
        
    }
}
