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
public class ejercicio5extension {
    public static void main(String[] args) {
       float media;
        int num1, num2;
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduzca dos notas enteras");
        num1=sc.nextInt();
        num2=sc.nextInt();
        media=(float) ((num1+num2)/2f);
        System.out.println("La media es: " + media);
        
       // System.out.println("La media es: " + (float)((num1+num2)/2)) ;
    }
}
