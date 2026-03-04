/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package metodos;

/**
 *
 * @author Alumno Tarde
 */
public class tablaMulti {
    public static void main(String[] args) {
      
       TablaMultiplicar(7);
       System.out.println (devuelveTablaMultiplicar(7));
    }
    public static int TablaMultiplicar(int a) {
        System.out.println("Tabla del " + a + " de manera númerica");
        for (int i=1;i<11;i++){
            System.out.println(a + " X " + i + " = " + (a*i));
        }
         System.out.println("-------------------------------");
        return a;
        
        
    }
    public static String devuelveTablaMultiplicar(int a) {
        String salida="Tabla del "+ a + "\n";
        for (int i=1;i<11;i++){
            salida += a + " X " + i + " = " + (a*i)+"\n";
        }
        return salida;
        
    }
}
