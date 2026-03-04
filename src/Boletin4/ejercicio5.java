/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Boletin4;

/**
 *
 * @author josed
 */
public class ejercicio5 {
    public static void main(String[] args) {
        System.out.println("Vamos a comprobar el mayor de tres números");
        System.out.println(maximo(2,4,1));
    }
    
    public static int maximo(int a,int b){
        return a>b ? a:b;
    }
    public static int maximo (int a,int b, int c){
        return maximo(a,maximo(b,c));
    }
}
