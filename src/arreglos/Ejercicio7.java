package arreglos;

import java.util.Scanner;

public class Ejercicio7 {

    public void iniciar() {

        Scanner sc = new Scanner(System.in);

        int[] numeros = new int[5];

        for(int i=0; i<numeros.length; i++) {

            System.out.print("Ingrese un numero impar: ");
            int numero = sc.nextInt();

            if(numero % 2 != 0) {

                numeros[i] = numero;

            } else {

                System.out.println("Debe ingresar un impar");
                i--;

            }

        }

        System.out.println("\nContenido:");

        for(int i=0; i<numeros.length; i++) {

            System.out.println(numeros[i]);

        }
        
        sc.close();

    }

}