/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Boletin1;

/**
 *
 * @author Alumno Tarde
 */
public class ejercicio6 {
    public static void main(String[] args) {
        double num1, num2,num3,num4;
        num1=5;
        num2=7.2;
        num3=10.7;
        num4=((num1+num2+num3)/3);
        System.out.println("La media es " + num4);
        // Este hace redondeo 
        System.out.println("Con round: " + Math.round(num4));
	// Truncado
	System.out.println("Con floor: " + Math.floor(num4));
	// Lo contrario a truncado
	System.out.println("Con ceil: " + Math.ceil(num4));
    }
}
