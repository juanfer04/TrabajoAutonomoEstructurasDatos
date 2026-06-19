package arraylist;

import java.util.ArrayList;
import java.util.Scanner;

public class Ejercicio5 {

    public void iniciar() {

        Scanner sc = new Scanner(System.in);

        ArrayList<Integer> numeros =
                new ArrayList<>();

        for(int i=0; i<4; i++) {

            System.out.print("Numero: ");
            numeros.add(sc.nextInt());

        }

        if(numeros.contains(10)) {

            System.out.println(
                    "El numero 10 fue encontrado");

        } else {

            System.out.println(
                    "El numero 10 no fue encontrado");

        }
        
        sc.close();

    }

}