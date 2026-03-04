/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Boletin4;

/**
 *
 * @author josed
 */
public class ejercicio7 {
    public static void main(String[] args) {
        System.out.println(esPrimo(7));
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
}
