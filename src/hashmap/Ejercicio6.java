package hashmap;

import java.util.HashMap;
import java.util.Scanner;

public class Ejercicio6 {

    public void iniciar() {

        Scanner sc = new Scanner(System.in);

        HashMap<String,Integer> inventario =
                new HashMap<>();

        System.out.print("Producto: ");
        String producto = sc.nextLine();

        System.out.print("Cantidad: ");
        int cantidad = sc.nextInt();

        inventario.put(producto, cantidad);

        System.out.println(
                "Inventario:");

        for(String nombre :
                inventario.keySet()) {

            System.out.println(
                    nombre +
                    " -> " +
                    inventario.get(nombre));

        }

        sc.close();
        
    }

}