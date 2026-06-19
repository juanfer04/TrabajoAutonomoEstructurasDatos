package hashmap;

import java.util.HashMap;
import java.util.Scanner;

public class Ejercicio5 {

    public void iniciar() {

        Scanner sc = new Scanner(System.in);

        HashMap<String,String> ciudades =
                new HashMap<>();

        ciudades.put("Armenia", "Quindio");
        ciudades.put("Pereira", "Risaralda");
        ciudades.put("Medellin", "Antioquia");

        System.out.print("Ciudad: ");
        String ciudad = sc.nextLine();

        if(ciudades.containsKey(ciudad)) {

            System.out.println(
                    "Departamento: " +
                    ciudades.get(ciudad));

        } else {

            System.out.println(
                    "Ciudad no encontrada");

        }
        
        sc.close();

    }

}