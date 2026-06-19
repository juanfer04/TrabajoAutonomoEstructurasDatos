package hashmap;

import java.util.HashMap;
import java.util.Scanner;

public class Ejercicio3 {

    public void iniciar() {

        Scanner sc = new Scanner(System.in);

        HashMap<String,String> telefonos =
                new HashMap<>();

        telefonos.put("Juan", "3001111111");
        telefonos.put("Ana", "3002222222");
        telefonos.put("Pedro", "3003333333");

        System.out.print("Nombre: ");
        String nombre = sc.nextLine();

        if(telefonos.containsKey(nombre)) {

            System.out.println(
                    "Telefono: " +
                    telefonos.get(nombre));

        } else {

            System.out.println(
                    "No encontrado");

        }
        
        sc.close();

    }

}