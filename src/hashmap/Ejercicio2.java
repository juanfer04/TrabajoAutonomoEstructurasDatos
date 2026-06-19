package hashmap;

import java.util.HashMap;
import java.util.Scanner;

public class Ejercicio2 {

    public void iniciar() {

        Scanner sc = new Scanner(System.in);

        HashMap<String,Integer> productos =
                new HashMap<>();

        productos.put("Arroz", 3000);
        productos.put("Leche", 4500);
        productos.put("Pan", 2000);

        System.out.print("Producto: ");
        String producto = sc.nextLine();

        if(productos.containsKey(producto)) {

            System.out.println(
                    "Precio: " +
                    productos.get(producto));

        } else {

            System.out.println(
                    "Producto no encontrado");

        }

        sc.close();
    }

}