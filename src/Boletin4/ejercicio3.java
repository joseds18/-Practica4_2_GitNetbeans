/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Boletin4;

/**
 *
 * @author josed
 */
public class ejercicio3 {
    public static void main(String[] args) {
        System.out.println(areaOvolumen(1));
    }
    
    static double areaOvolumen(double n){
        double altura=5.4;
        double radio= 3.2;
                
        if(n==1){
            double area;
            return area = (Math.PI*2)*radio*(altura+radio);
        }else if (n==2){
            double volumen;
            return  volumen=Math.PI*radio*radio*altura;
        }else
        return n;
    }
}
