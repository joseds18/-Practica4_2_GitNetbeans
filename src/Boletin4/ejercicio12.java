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
public class ejercicio12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Pedimos los operandos y la operación
        System.out.print("Introduce el primer número entero: ");
        int num1 = sc.nextInt();

        System.out.print("Introduce el segundo número entero: ");
        int num2 = sc.nextInt();
        int operacion = 0;
        boolean opcionValida = false;

        // 🔁 Repetimos hasta que la opción sea válida (entre 1 y 4)
        do {
            try {
                System.out.println("\nSelecciona la operación a realizar:");
                System.out.println("1 - Sumar");
                System.out.println("2 - Restar");
                System.out.println("3 - Multiplicar");
                System.out.println("4 - Dividir");
                System.out.print("Opción: ");
                operacion = sc.nextInt();

                if (operacion < 1 || operacion > 4) {
                    // Lanzamos una excepción si la opción no es válida
                    throw new IllegalArgumentException("❌ Error: opción no válida. Debe ser un número entre 1 y 4.");
                }

                opcionValida = true; // Si llegamos aquí, la opción es correcta

            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }while (operacion < 1 || operacion > 4);
        // Llamamos a la función calculadora
        double resultado = calculadora(num1, num2, operacion);

        // Mostramos el resultado
        System.out.println("El resultado es: " + resultado);
    }

    /**
     * Función calculadora()
     * Recibe dos números enteros y un código de operación:
     * 1 = suma, 2 = resta, 3 = multiplicación, 4 = división
     * Devuelve el resultado como double.
     */
    public static double calculadora(int num1, int num2, int operacion) {
        double resultado = 0;

        switch (operacion) {
            case 1: // suma
                resultado = num1 + num2;
                break;
            case 2: // resta
                resultado = num1 - num2;
                break;
            case 3: // multiplicación
                resultado = num1 * num2;
                break;
            case 4: // división
                if (num2 == 0) {
                    System.out.println("Error: no se puede dividir entre cero.");
                    resultado = Double.NaN; // Not a Number
                } else {
                    resultado = (double) num1 / num2;
                }
                break;
            default:
                System.out.println("Operación no válida. Usa 1, 2, 3 o 4.");
                resultado = Double.NaN;
        }

        return resultado;
    }
}
