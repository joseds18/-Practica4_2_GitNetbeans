/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Boletin4;

/**
 *
 * @author josed
 */
public class ejercicio8 {
    public static void main(String[] args) {
        System.out.println(divisoresPrimo(96));
    }
    
    public static boolean esPrimo(int n){
        int cont = 1;
        for(int i=2;i<n;i++){
        if(n%i==0){
        return false;
        }
        }
        return true;
        
    }
    
    public static int divisoresPrimo(int n){
        int cont = 1;
        for(int i=2;i<n;i++){
        if(n%i==0){
        cont++;
            System.out.println("El número: " +i+" es divisor de "+ n);
        }
        }
        return n;
    
        
    
    
    }
}
