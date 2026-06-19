package arreglos;

import java.util.Scanner;

public class Ejercicio4 {

    public void iniciar() {

        Scanner sc = new Scanner(System.in);

        int[] numeros = new int[8];

        int pares = 0;
        int impares = 0;

        for(int i=0; i<8; i++) {

            System.out.print("Numero: ");
            numeros[i] = sc.nextInt();

            if(numeros[i] % 2 == 0) {

                pares++;

            } else {

                impares++;

            }

        }

        System.out.println("Pares: " + pares);
        System.out.println("Impares: " + impares);
        
        sc.close();

    }

}