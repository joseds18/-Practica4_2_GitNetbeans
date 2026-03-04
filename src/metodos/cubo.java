/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package metodos;

/**
 *
 * @author Alumno Tarde
 */
public class cubo {
    public static void main(String[] args) {
        double numero = 3.6;
        double resultado= HacerCubo(numero);
        System.out.println("El número " + numero + " elevado al cubo es: " + resultado);
    }
    
    public static double HacerCubo(double numero) {
        return Math.pow(numero, 3);
    }
}
