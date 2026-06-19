package arreglos;

import java.util.Scanner;

public class Ejercicio9 {

    public void iniciar() {

        Scanner sc = new Scanner(System.in);

        System.out.print("Filas: ");
        int filas = sc.nextInt();

        System.out.print("Columnas: ");
        int columnas = sc.nextInt();

        int[][] matriz =
                new int[filas][columnas];

        int suma = 0;
        int mayor = Integer.MIN_VALUE;

        for(int fila=0; fila<filas; fila++) {

            for(int columna=0;
                columna<columnas;
                columna++) {

                System.out.print(
                        "Valor [" +
                        fila +
                        "][" +
                        columna +
                        "]: ");

                matriz[fila][columna] =
                        sc.nextInt();

                suma += matriz[fila][columna];

                if(matriz[fila][columna] > mayor) {

                    mayor =
                            matriz[fila][columna];

                }

            }

        }

        System.out.println("\nSuma total: " + suma);
        System.out.println("Numero mayor: " + mayor);
        
        sc.close();

    }

}