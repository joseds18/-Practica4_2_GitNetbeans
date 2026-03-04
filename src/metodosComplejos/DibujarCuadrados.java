/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package metodosComplejos;

/**
 *
 * @author Alumno Tarde
 */
public class DibujarCuadrados {
     public static void main(String[] args) {
        dibujarCuadrado(3);  
        VacioCuadrado(3);
    }
    public static void dibujarCuadrado(int lado) {
       for(int i=0;i < lado; i++){
           for(int j=0;j < lado; j++){
               System.out.print("* ");
              
           }
            System.out.println();
       }
    
}
    public static void VacioCuadrado(int lado){
        for(int i=0;i < lado; i++){
           for(int j=0;j < lado; j++){
            if(i==0 || i==lado -1 || j== 0 || j == lado-1)
                System.out.print("* ");
            else
                   System.out.println(" ");
        }
           System.out.println();
        }
    }   
}
