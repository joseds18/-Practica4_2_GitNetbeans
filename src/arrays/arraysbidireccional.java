/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package arrays;

/**
 *
 * @author josed
 */
public class arraysbidireccional {
    public static void main(String[] args) {
        // Declarar e inicializar un array bidimensional (5 jugadores, 4 rondas)
        int[][] puntuaciones = {
            {15, 20, 25, 10}, // Puntuaciones del jugador 1
            {30, 25, 10, 15}, // Puntuaciones del jugador 2
            {20, 30, 35, 40}, // Puntuaciones del jugador 3
            {10, 15, 20, 15}, // Puntuaciones del jugador 4
            {50, 45, 40, 35}  // Puntuaciones del jugador 5
        };

        // Mostrar la matriz completa
        System.out.println("Puntuaciones iniciales:");
        for (int i = 0; i < puntuaciones.length; i++) {
            for (int j = 0; j < puntuaciones[i].length; j++) {
                System.out.print(puntuaciones[i][j] + "\t");
            }
            System.out.println();
        }

        // Calcular y mostrar el promedio de cada jugador
        System.out.println("\nPromedio de puntuaciones por jugador:");
        for (int i = 0; i < puntuaciones.length; i++) {
            int suma = 0;
            for (int j = 0; j < puntuaciones[i].length; j++) {
                suma += puntuaciones[i][j];
            }
            double promedio = (double) suma / puntuaciones[i].length;
            System.out.println("Jugador " + (i + 1) + ": " + promedio);
        }

        // Encontrar la puntuación máxima y su posición
        int maxPuntuacion = Integer.MIN_VALUE;
        int jugadorMax = -1, rondaMax = -1;
        for (int i = 0; i < puntuaciones.length; i++) {
            for (int j = 0; j < puntuaciones[i].length; j++) {
                if (puntuaciones[i][j] > maxPuntuacion) {
                    maxPuntuacion = puntuaciones[i][j];
                    jugadorMax = i;
                    rondaMax = j;
                }
            }
        }
        System.out.println("\nPuntuación más alta: " + maxPuntuacion);
        System.out.println("Lograda por el Jugador " + (jugadorMax+1) + " en la Ronda " + (rondaMax+1));

        // Modificar las puntuaciones (aumentar +5 a las puntuaciones menores a 20)
        System.out.println("\nModificando puntuaciones menores a 20 (+5):");
        for (int i = 0; i < puntuaciones.length; i++) {
            for (int j = 0; j < puntuaciones[i].length; j++) {
                if (puntuaciones[i][j] < 20) {
                    puntuaciones[i][j] += 5;
                }
                System.out.print(puntuaciones[i][j] + "\t");
            }
            System.out.println();
        }
    }
}
 

