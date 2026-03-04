/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Boletin4;

/**
 *
 * @author josed
 */
public class ejercicio9 {
    public static void main(String[] args) {
        divisoresPrimo(200);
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
    
    public static void divisoresPrimo(int n){
        System.out.println("Divisores primos de " + n + ":");
        for(int i = 2; i <= n; i++){
            // comprobamos si 'i' divide a 'n' y si además 'i' es primo
            if(n % i == 0 && esPrimo(i)){
                System.out.println(i);
            }
        }
    }
        
        
    
    }

