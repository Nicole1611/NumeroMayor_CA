/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.nmayor;

/**
 *
 * @author User
 */
public class NMayor {    

    public static void main(String[] args) {

         int repeticiones = 10;
        int resultado = 0;

        //ALGORITMO A - Math.max 
        System.out.println("Numero a: 9 , Numero b: 5");
        System.out.println("Repeticiones: " + repeticiones);
        
        long sumaM = 0;
        for (int i = 0; i < repeticiones; i++) {
             long inicioMath = System.nanoTime();
            resultado = A(9, 5);
            long finMath = System.nanoTime();
            long tiempoMath = finMath - inicioMath;
            sumaM = sumaM + tiempoMath;
            System.out.println("Repeticion " + (i + 1) + ": " + tiempoMath + " ns");
        }
        long promedioM = sumaM / repeticiones;
        System.out.println("Numero mayor: " + resultado);
        System.out.println("Suma: " + sumaM);
        System.out.println("Promedio: " + promedioM + " ns");
        System.out.println("");

        //ALGORITMO B - if-else
        System.out.println("Numero a: 9, Numero b: 5");
        System.out.println("Repeticiones: " + repeticiones);
        
        
        long sumaIf = 0;
        for (int i = 0; i < repeticiones; i++) {
            long inicioIf = System.nanoTime();
            resultado = B(9, 5);
            long finIf = System.nanoTime();
            long tiempoIf = finIf - inicioIf;
            sumaIf = sumaIf + tiempoIf; 
            System.out.println("Repeticion " + (i + 1) + ": " + tiempoIf + " ns");
        }
        long promedioIf = sumaIf / repeticiones;
         
        System.out.println("Numero mayor: " + resultado);
        System.out.println("Suma: " + sumaIf);
        System.out.println("Promedio: " + promedioIf + " ns");
    }

    public static int A(int a, int b) {
        return Math.max(a, b);
    }

    public static int B(int a, int b) {
        if (a > b) {
            return a;
        } else {
            return b;
        }
    }
}


