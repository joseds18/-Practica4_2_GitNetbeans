/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package arrays;

/**
 *
 * @author Alumno Tarde
 */
public class bidireccional {
    public static void main(String[] args) {
//        int tablaA[] = {23,5,67,2,4,3};
        //int tablaB[] = {1,14,91,4,21,14,15,17};
        int irregular[][] = {{1,2,3},{4,5,6,7},{},{8,9}};
        
        
       for (int fila=0;fila<irregular.length;fila++){
            int columnas = (irregular[fila] == null) ? 0: irregular[fila].length;
            for (int columna=0;columna<irregular[fila].length;columna++){
                    irregular[fila][columna]=fila+columna;
                }
            }

          for(int[]fila: irregular){
            if(fila!=null){
                for(int elemento:fila){
                System.out.print(elemento+", ");
                }
            }
            System.out.println("");
        }
        
        
        
//        for (int fila=0;fila<irregular.length;fila++){
//            int columnas = (irregular[fila] == null) ? 0: irregular[fila].length;
//            for (int columna=0;columna<irregular[fila].length;columna++){
//                //System.out.print(irregular[fila][columna] +" ");
//            }
//              //  System.out.println(" ");
//            }
        
        
      
        
        
        
//        boolean para= false;
//        for(int fila=0;fila<tablaA.length && !para;fila++) {
//            if (tablaA[fila] %2 !=0){
//               // System.out.println(tablaA[fila]);
//                para=true;
//            
//            }
//        } 
//    }
//    
    
}
}
