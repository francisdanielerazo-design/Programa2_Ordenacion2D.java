/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.programa2_ordenacion2d.java;

/**
 *
 * @author Hp
 */
import java.util.Arrays;
public class Programa2_Ordenacion2DJava {

    public static void main(String[] args) {
       
         int[][] matriz = {
            {9, 2, 7},
            {5, 8, 1},
            {4, 3, 6}
        };

        int fila_ordenar = 1;
        System.out.println("Matriz original:");
        imprimirmatriz(matriz);
        ordenarfila(matriz, fila_ordenar);
        System.out.println("\nmatriz con la fila " + fila_ordenar + " ordenada:");
        imprimirmatriz(matriz);
    }
    public static void ordenarfila(int[][] matriz, int fila) {
        if (fila >= 0 && fila < matriz.length) {
            Arrays.sort(matriz[fila]);
        } else {
            System.out.println("indice de fila no valido.");
        }
    }
    
    public static void imprimirmatriz(int[][] matriz) {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();

}
    }
}
