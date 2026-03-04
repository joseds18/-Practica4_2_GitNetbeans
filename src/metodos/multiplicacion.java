/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package metodos;

/**
 *
 * @author Alumno Tarde
 */
public class multiplicacion {
    public static void main(String[] args) {
        double num1=5.6;
        double num2=7.2;
        double resultado= multiplicar(num1,num2);
        System.out.println("El resultado de la multiplicación es: " + resultado);
        
    }
    public static double multiplicar(double a, double b) {
        return a*b;
    }
}
