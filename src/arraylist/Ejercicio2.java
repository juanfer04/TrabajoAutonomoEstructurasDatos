package arraylist;

import java.util.ArrayList;
import java.util.Scanner;

public class Ejercicio2 {

    public void iniciar() {

        Scanner sc = new Scanner(System.in);

        System.out.print("Cantidad de nombres: ");
        int n = sc.nextInt();
        sc.nextLine();

        ArrayList<String> nombres =
                new ArrayList<>();

        for(int i=0; i<n; i++) {

            System.out.print("Nombre: ");
            nombres.add(sc.nextLine());

        }

        System.out.println("\nLista:");

        for(int i=0; i<nombres.size(); i++) {

            System.out.println(
                    nombres.get(i));

        }

        
        sc.close();
        
    }

}