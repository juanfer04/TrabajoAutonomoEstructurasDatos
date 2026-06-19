package arreglos;

import java.util.Scanner;

public class Ejercicio1 {

    public void iniciar() {

        Scanner sc = new Scanner(System.in);

        System.out.print("Cantidad de numeros: ");
        int n = sc.nextInt();

        int[] numeros = new int[n];

        for(int i=0; i<n; i++) {

            System.out.print("Numero " + (i+1) + ": ");
            numeros[i] = sc.nextInt();

        }

        System.out.println("\nContenido del arreglo:");

        for(int i=0; i<n; i++) {

            System.out.println(numeros[i]);

        }
        
        sc.close();

    }

}