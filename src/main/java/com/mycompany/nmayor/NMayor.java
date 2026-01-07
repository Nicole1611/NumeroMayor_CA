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

         int repeticiones = 40;
        int resultado = 0;

        // -------- Math.max --------
        long inicioMath = System.nanoTime();

        for (int i = 0; i < repeticiones; i++) {
            resultado = A(2, 4);
        }

        long finMath = System.nanoTime();
        long tiempoMath = finMath - inicioMath;

        // -------- if-else --------
        long inicioIf = System.nanoTime();

        for (int i = 0; i < repeticiones; i++) {
            resultado = B(2, 4);
        }

        long finIf = System.nanoTime();
        long tiempoIf = finIf - inicioIf;


        System.out.println("Numero a = 2, Numero b = 4");
        System.out.println("Numero mayor: " + resultado);
        System.out.println("Repeticiones: 80");
        System.out.println("Tiempo Math.max: " + tiempoMath + " ns");
        System.out.println("");
         System.out.println("Numero a = 2, Numero b = 4");
        System.out.println("Numero mayor: " + resultado);
        System.out.println("Repeticiones: 40");
        System.out.println("Tiempo if-else: " + tiempoIf + " ns");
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


