/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package arrays;

import java.util.Arrays;

/**
 *
 * @author josed
 */
public class Matrices {
    public static void main(String[] args) {
        // Ejemplo de matriz
        int matriz [][]= {
            {1, 2, 3},
            {4, 5, 6},
            {8, 2, 2}
        };

        System.out.println("Matriz original:");
        imprimirMatriz(matriz);

        // Calcular la traspuesta
        int traspuesta [][]= calcularTraspuesta(matriz);

        System.out.println("Matriz traspuesta:");
        imprimirMatriz(traspuesta);
    }

    public static int[][] calcularTraspuesta(int[][] matriz) {
        int filas = matriz.length;
        int columnas = matriz[0].length;

        // Crear una nueva matriz con dimensiones invertidas
        int[][] traspuesta = new int[columnas][filas];
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                traspuesta[j][i] = matriz[i][j];
            }
        }
        return traspuesta;
    }

    public static void imprimirMatriz(int matriz[][]) {
        for (int fila []: matriz) {
            System.out.println(Arrays.toString(fila));
           
        }
    }
}
