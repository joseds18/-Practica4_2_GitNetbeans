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
public class ejercicio2 {
      public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduzca el primer número");
        int inferior = sc.nextInt();
        System.out.println("Introduzca el último número");
        int superior = sc.nextInt();
        mostrar(inferior, superior);
    }
    
    public static void mostrar(int n1, int n2) {
        for (int i = n1; i <= n2; i++) {
            System.out.println(i);
        }
    }
    
    }

