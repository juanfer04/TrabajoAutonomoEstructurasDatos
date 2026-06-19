package arraylist;

import java.util.ArrayList;
import java.util.Scanner;

public class Ejercicio7 {

    public void iniciar() {

        Scanner sc = new Scanner(System.in);

        ArrayList<Integer> numeros =
                new ArrayList<>();

        int suma = 0;

        while(numeros.size() < 10) {

            System.out.print(
                    "Ingrese un numero par: ");

            int numero = sc.nextInt();

            if(numero % 2 == 0) {

                numeros.add(numero);

            } else {

                System.out.println(
                        "Solo numeros pares");

            }

        }

        for(int i=0; i<numeros.size(); i++) {

            suma += numeros.get(i);

        }

        System.out.println(
                "Sumatoria: " + suma);
        
        sc.close();

    }

}