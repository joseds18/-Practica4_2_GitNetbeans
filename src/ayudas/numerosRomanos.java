/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ayudas;

/**
 *
 * @author Alumno Tarde
 */
public class numerosRomanos {
    public static void main(String[] args) {
        numtoRomano(1357);
    }
    
    static String numtoRomano(int num){
        if (num > 3999 || num < 1)
            return "Número invalido";
        
        
        int miles,centenas,decenas,unidades;
        miles=num/1000;
        centenas=num/100 %10;
        decenas=num/10 % 10;
        unidades=num %10;
        
        System.out.println(miles);
        System.out.println(centenas);
        System.out.println(decenas);
        System.out.println(unidades);
       return "hola";
    }
}
