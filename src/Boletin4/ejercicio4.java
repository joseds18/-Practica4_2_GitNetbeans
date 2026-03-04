/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Boletin4;

import java.util.Scanner;

/**
 *
 * @author josed
 */
public class ejercicio4 {
    public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);
        System.out.println("Introduzca el primer número");
        int n1 = sc.nextInt();
        System.out.println("Introduzca el segundo número");
        int n2 = sc.nextInt();
        System.out.println("El máximo de los dos es "  + maximo(n1, n2));
        System.out.println("Introduzca un tercer número");
        int n3 = sc.nextInt();
        System.out.println("El máximo de los tres números es " + maximo(n1, n2, n3));
        System.out.println("Introduzca un cuarto número");
        int n4 =sc.nextInt();
        System.out.println("El máximo de los cuatro números es " + maximo(n1,n2,n3,n4));
    }
    // al usar a>b preguntamos cual es mayor en un boolean que devuelve mayor y menor, luego usamos maximo com o referencia para hacer que c y d se conviertan en a y en b en función de lo que necesitimos
    public static int maximo(int a, int b) {
        
        return a>b ? a : b;
    }
    
    public static int maximo(int a, int b, int c) {
        return maximo(a, maximo(b,c));
    }
    
    public static int maximo(int a, int b, int c, int d) {
        return maximo(a, maximo(b, c, d));
    }
}
