package arraylist;

import java.util.ArrayList;
import java.util.Scanner;

public class Ejercicio3 {

    public void iniciar() {

        Scanner sc = new Scanner(System.in);

        ArrayList<Integer> numeros =
                new ArrayList<>();

        for(int i=0; i<4; i++) {

            System.out.print("Numero: ");
            numeros.add(sc.nextInt());

        }

        System.out.println(
                "Primer elemento: "
                        + numeros.get(0));

        System.out.println(
                "Ultimo elemento: "
                        + numeros.get(
                        numeros.size()-1));
        
        sc.close();

    }

}