/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package metodos;

/**
 *
 * @author Alumno Tarde
 */
public class menu {
    public static void main(String[] args) {
        menu(40);
    }
    static void menu(int n){
        System.out.println("*****************");
        for (int i=1; i<n;i++){
            if(i<10){
                System.out.println("* "+ i + " -- Opcion " + i +" *");
            }else{
                System.out.println("* "+ i + "  Opcion " + i +" *");
            }
        }
        System.out.println("* " + n + "   Salir    *");
        System.out.println("*****************");
    }
}
