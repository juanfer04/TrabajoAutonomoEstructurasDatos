package arraylist;

import java.util.ArrayList;
import java.util.Scanner;

public class Ejercicio1 {

    public void iniciar() {

        Scanner sc = new Scanner(System.in);

        System.out.print("Cantidad de numeros: ");
        int n = sc.nextInt();

        ArrayList<Integer> numeros =
                new ArrayList<>();

        for(int i=0; i<n; i++) {

            System.out.print("Numero: ");
            numeros.add(sc.nextInt());

        }

        System.out.println("\nContenido:");

        for(int i=0; i<numeros.size(); i++) {

            System.out.println(
                    numeros.get(i));

        }

        
        sc.close();
        
    }

}