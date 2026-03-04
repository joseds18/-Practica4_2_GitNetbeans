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
public class ejercicio15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] t = new int[5];
        int desechados = rellenaPares(t, sc);

        System.out.print("Array lleno con pares: ");
        for (int x : t) System.out.print(x + " ");
        System.out.println("\nImpares desechados: " + desechados);
    }

    static int rellenaPares(int[] t, Scanner sc) {
        int cont = 0, impares = 0;
        while (cont < t.length) {
            System.out.print("Introduce un número: ");
            int n = sc.nextInt();
            if (n % 2 == 0) t[cont++] = n;
            else impares++;
        }
        return impares;
    }
}
