package arraylist;

import java.util.ArrayList;
import java.util.Scanner;

public class Ejercicio6 {

    public void iniciar() {

        Scanner sc = new Scanner(System.in);

        ArrayList<Integer> numeros =
                new ArrayList<>();

        int pares = 0;
        int impares = 0;

        for(int i=0; i<8; i++) {

            System.out.print("Numero: ");
            numeros.add(sc.nextInt());

        }

        for(int i=0; i<numeros.size(); i++) {

            if(numeros.get(i) % 2 == 0) {

                pares++;

            } else {

                impares++;

            }

        }

        System.out.println(
                "Pares: " + pares);

        System.out.println(
                "Impares: " + impares);

        sc.close();
        
    }

}