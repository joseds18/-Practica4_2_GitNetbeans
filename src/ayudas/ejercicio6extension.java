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
public class ejercicio6extension {
    public static void main(String[] args) {
        int media;
       float num1, num2,num3;
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduzca tres notas enteras");
        num1=sc.nextInt();
        num2=sc.nextInt();
        num3=sc.nextInt();
        media=(int) ((num1+num2+num3)/3);
        System.out.println("La media es: " + media);
        
       // System.out.println("La media es: " + (int)((num1+num2+num3)/3)) ;
    }
}
