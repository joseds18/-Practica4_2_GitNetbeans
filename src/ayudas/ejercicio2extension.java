/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ayudas;

/**
 *
 * @author Alumno Tarde
 */
public class ejercicio2extension {
    public static void main(String[] args) {
        test1();
        test2();
    }
    static void test1(){
        int a=1;
        a=a++;
        System.out.println("Test 1: a vale: "+ a);
    }
    
    static void test2(){
        String cad="AA"; char letra= 'a'; int num1=1;
        cad+=letra;cad+=num1;
        cad+=1+2;
        System.out.println(cad);
    }
}
