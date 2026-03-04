/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package arrays;

/**
 *
 * @author Alumno Tarde
 */
public class primero {

    public static int contarOcurrencias(int[] array, int valor) {
        int contador = 0;
        for (int num : array) {
            if (num == valor) {
                contador++;
            }
        }
        return contador;
    }

    public static void main(String[] args) {
        int[] numeros = {1, 2, 3, 4, 2, 5, 2};
        int ocurrencias = contarOcurrencias(numeros, 2);
        System.out.println("Ocurrencias de 2: " + ocurrencias);
    }
}

