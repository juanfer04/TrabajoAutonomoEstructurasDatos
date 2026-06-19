package arraylist;

import java.util.ArrayList;
import java.util.Scanner;

public class Ejercicio4 {

    public void iniciar() {

        Scanner sc = new Scanner(System.in);

        System.out.print("Cantidad: ");
        int n = sc.nextInt();

        ArrayList<Double> numeros =
                new ArrayList<>();

        double suma = 0;

        for(int i=0; i<n; i++) {

            System.out.print("Numero: ");
            numeros.add(sc.nextDouble());

        }

        for(int i=0; i<numeros.size(); i++) {

            suma += numeros.get(i);

        }

        System.out.println(
                "Suma total: " + suma);
        
        sc.close();

    }

}
