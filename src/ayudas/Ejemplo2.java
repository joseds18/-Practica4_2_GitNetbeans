/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ayudas;

import java.util.Scanner;

/**
 *
 * @author Alumno Tarde
 */
public class Ejemplo2 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        double numero, decimal;
        int entero,contaEntero=0,contaDecimal=0;
        
        System.out.println("Introduzca un número");
        numero=sc.nextDouble();
        entero=(int) numero;
        decimal= numero - entero;
        
        
       while (entero%10!=0){
        contaEntero++;
        entero=entero/10;
        System.out.println("Este es el entero " + entero);
       }
       while((int)(decimal *10)!=0){
           contaDecimal++;
           decimal=decimal*10 -(decimal -(int)(decimal*10));
           System.out.println("Numero en bucle " + decimal);
       }
       System.out.println("El numero de digitos es "+(contaEntero+contaDecimal));
    }
}
