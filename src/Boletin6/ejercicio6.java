/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Boletin6;

/**
 *
 * @author josed
 */
public class ejercicio6 {
    public static void main(String[] args) {
        String cadena="Hola mundo";
        System.out.println("La cadena original es: " + cadena);
        System.out.println("La cadena al reves es: " + cadenaInvertida(cadena));
        System.out.println("La cadena con distintos caracteres es: " + cambioCaracteres(cadena));
        
        
    }
    public static String cadenaInvertida(String cadena){
        String invertida="";
        for(int i=cadena.length()-1;i>=0;i--){
            invertida+=cadena.charAt(i);
        
        }
        
        return invertida;
    }
    
    public static String cambioCaracteres(String cadena){
        String nuevaCadena="";
        char c = 0;
        for(int i=0;i<cadena.length();i++){
            c=cadena.charAt(i);
            
            switch(c){
                case 'a':
                case 'á':
                case 'Á':
                case 'A':
                     nuevaCadena+='@';  
                     break;
                     
                case 'e':
                case 'é':
                case 'É':
                case 'E':
                     nuevaCadena+='3'; 
                     break;
                case 'D':
                case 'd':
                     nuevaCadena+='p'; 
                     break;
                
                case 'm':
                case 'M':
                     nuevaCadena+='w';
                     break;
                
                default:
                    nuevaCadena+=c;
                
        }
        }
        return nuevaCadena;
        
    
    
    
    
    
    }
    
    
    
    
}
