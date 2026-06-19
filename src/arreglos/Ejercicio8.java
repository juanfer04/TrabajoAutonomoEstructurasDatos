package arreglos;

import java.util.Scanner;

public class Ejercicio8 {

    public void iniciar() {

        Scanner sc = new Scanner(System.in);

        int[][] matriz = new int[3][3];

        for(int fila=0; fila<3; fila++) {

            for(int columna=0; columna<3; columna++) {

                System.out.print("Valor [" +
                        fila + "][" +
                        columna + "]: ");

                matriz[fila][columna] =
                        sc.nextInt();

            }

        }

        System.out.println("\nMATRIZ");

        for(int fila=0; fila<3; fila++) {

            for(int columna=0; columna<3; columna++) {

                System.out.print(
                        matriz[fila][columna]
                                + "\t");

            }

            System.out.println();
            
            sc.close();

        }

    }

}