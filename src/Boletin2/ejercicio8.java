/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Boletin2;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 *
 * @author Alumno Tarde
 */
public class ejercicio8 {
    public static void main(String[] args) {
       ecuacion2Grado();
    }
    static double pedirDoble(String mensaje){
    Scanner sc= new Scanner(System.in);
    double dato=0;
    boolean correcto;
    do{
        correcto=false;
            try{
                System.out.println(mensaje);
                dato=sc.nextDouble();
                correcto=true;
            }catch(InputMismatchException e){
                System.out.println("Debe introducir un número");
                sc.nextLine();
            }
    }while(!correcto);
    return dato;
    }
    static void ecuacion2Grado(){
        double raiz1=0, raiz2=0;
        double a=pedirDoble("Introduzca a: ");
        double b=pedirDoble("Introduzca b: ");
        double c=pedirDoble("Introduzca c: ");
        
        double discriminante= b*b -4*a*c;
        if(discriminante<0){
            System.out.println("La ecuación no tiene soluciones en el plano real");
        }else{
            raiz1=(-b+Math.sqrt(discriminante))/2*a;
            raiz1=(-b-Math.sqrt(discriminante))/2*a;
            System.out.println("Las soluciones son: " + raiz1 + "\n");
             System.out.println("Las soluciones son: " + raiz2 + "\n");
        }
        
        
    }
    
}
