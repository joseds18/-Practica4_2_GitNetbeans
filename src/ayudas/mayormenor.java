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
public class mayormenor {
    public static void main(String[] args) {
        boolean esPrimerDato = true;
        int mayor = 0, menor =0,numMayor=0,numMenor=0,dato,n;
        Scanner sc= new Scanner(System.in);
         System.out.println("Número de veces:");
        n= sc.nextInt();
        dato=sc.nextInt();
        
        for(int i =0;i<n;i++){
        dato=sc.nextInt();
        
        }
        if (esPrimerDato){
                mayor = dato;
                menor = dato;
                esPrimerDato = false;
            }
        if(dato == mayor){
        numMayor++;
        }else if(dato>mayor){
            mayor= dato;
            numMayor=1;
        }
        if (dato== menor){
        numMenor++;
        }else if (dato<menor){
           menor= dato;
           numMenor = 1;
        }
        System.out.println("Mayor:" + mayor + " -> " + numMayor + " veces");
        System.out.println("Menor:" + menor + " -> " + numMenor + " veces");
    }
}
