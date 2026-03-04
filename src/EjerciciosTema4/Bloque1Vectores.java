/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package EjerciciosTema4;

import java.util.Scanner;

/**
 *
 * @author josed
 */
public class Bloque1Vectores {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int [] numeros= new int [10];
        double suma=0;
        for (int i=0;i<numeros.length;i++){
            System.out.print("Número " + (i + 1) + ": ");
            numeros[i] = sc.nextInt();
            
        }
        System.out.print("\nLos números introducidos son: ");
        for (int i = 0; i < numeros.length; i++) {
            if (i < numeros.length - 1) {
                System.out.print(numeros[i] + ", ");
            } else {
                System.out.print(numeros[i]); 
            }
        }
      
        System.out.print("\nNúmeros en orden inverso: ");
        for (int i = numeros.length - 1; i >= 0; i--) {
            if (i > 0) {
                System.out.print(numeros[i] + ", ");
            } else {
                System.out.print(numeros[i]); // último sin coma
            }
        }
        
        for (int i=0; i<numeros.length;i++){
            suma+=numeros[i];
            
        }
        double media=suma/10;
        System.out.println(); 
        System.out.println(" La media es " +media);
        
        int mayor = numeros[0];
        int menor = numeros[0];
        int posMayor = 0;
        int posMenor = 0;

        for (int i = 1; i < numeros.length; i++) {
            if (numeros[i] > mayor) {
                mayor = numeros[i];
                posMayor = i;
            }
            if (numeros[i] < menor) {
                menor = numeros[i];
                posMenor = i;
            }
        }

        // Mostrar resultados finales
        System.out.println("\n\n📊 Resultados:");
        System.out.printf("Media aritmética: %.2f%n", media);
        System.out.println("Valor mayor: " + mayor + " (posición " + (posMayor + 1) + ")");
        System.out.println("Valor menor: " + menor + " (posición " + (posMenor + 1) + ")");
    }
}
