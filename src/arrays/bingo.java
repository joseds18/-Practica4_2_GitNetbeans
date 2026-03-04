/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package arrays;

import java.util.Random;
import java.util.Scanner;

/**
 *
 * @author Alumno Tarde
 */
public class bingo {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        
        boolean b=false;
        Random random = new Random();
        int contador=0;
        char letra = sc.next().charAt(0);
        do{
            int numAleatorio=random.nextInt(90 +1);
            do{
            if(numAleatorio!=0){
                for(int i=0;i<9;i++){
                    for(int j=0;j<10;j++){
                        
                    }
                    System.out.print( numAleatorio+" /t"); 
                    
                }
              System.out.println(" ");
            }
                contador++;
            }while(contador<=91);
        //if()
        }while(b !=true);
        }
}

