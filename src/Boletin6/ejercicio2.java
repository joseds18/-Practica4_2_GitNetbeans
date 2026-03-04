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
public class ejercicio2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("¿Cuántos números deseas introducir?: ");
        int n = sc.nextInt();
        int[] numeros = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Número " + (i + 1) + ": ");
            numeros[i] = sc.nextInt();
        }

        System.out.print("\nNúmeros en orden inverso: ");
        for (int i = n - 1; i >= 0; i--) {
            if (i > 0) System.out.print(numeros[i] + ", ");
            else System.out.print(numeros[i]);
        }
    }
}
