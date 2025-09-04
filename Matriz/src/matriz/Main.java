/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package matriz;

/**
 *
 * @author Fernando
 */

import java.util.Scanner;
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
    }
    
    public static void matriz()
    {
    Scanner scanner =new Scanner(System.in); //se intancia escaner
    int [][] matriz=new int[3][3]; // se instancia matriz
    int suma=0;
    int total_elementos=0;
    double promedio=0d;
    System.out.println("Ingrese los valores de la matriz");
    
    for(int i=0;i<matriz.length;i++){
    total_elementos += matriz[i].length;
    
    for (int j=0;j<matriz[i].length;j++){
    System.out.println("Porfavor ingrese la pocision ["+i+"]["+j+"]");
    matriz[i][j]=scanner.nextInt();
    }
    }
    System.out.println("La matriz ingresada es:");
    
    for (int x=0;x<matriz.length;x++){
    
        for (int y=0;y<matriz[x].length;y++){
        System.out.println(matriz[x][y]+" ");
        suma += matriz[x][y];
        
        }
        System.out.println();   
    }
    
    promedio=(double)suma/total_elementos;
    System.out.println(suma+"es la suma de los elementos ingresados,la cantidad de elementos ingresados es"+total_elementos);
    System.out.println("El promedio de edad es: "+promedio); 
    }  
}
