package arreglos;

import java.util.Scanner;

public class Ejercicio2 {

    public void iniciar() {

        Scanner sc = new Scanner(System.in);

        System.out.print("Cantidad de nombres: ");
        int n = sc.nextInt();
        sc.nextLine();

        String[] nombres = new String[n];

        for(int i=0; i<n; i++) {

            System.out.print("Nombre " + (i+1) + ": ");
            nombres[i] = sc.nextLine();

        }

        System.out.println("\nLista de nombres:");

        for(int i=0; i<n; i++) {

            System.out.println(nombres[i]);

        }
        
        sc.close();

    }

}