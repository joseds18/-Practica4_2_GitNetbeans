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
public class Letras_y_Números {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numero;
        char letra;
        
        System.out.println("Introduzca un numero");
        numero=sc.nextInt();
        
        System.out.println("El numero introducido es " + numero);
        
        System.out.println("Introduzca una letra");
        sc.nextLine();
        letra= sc.nextLine().charAt(0);
        
        System.out.println("La letra que ha introducido es " + letra);
        
        String frase;
        System.out.println("Introduzca una frase");
        frase =  sc.nextLine();
        System.out.println("La frase es: \""+frase +"\"");
        
        double doble;
        System.out.println("Introduzca un numero");
        doble =  sc.nextDouble();
        System.out.println("El numero es: " + doble);
        
                          
        
        
    }
}
