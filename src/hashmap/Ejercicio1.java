package hashmap;

import java.util.HashMap;

public class Ejercicio1 {

    public void iniciar() {

        HashMap<Integer, String> estudiantes =
                new HashMap<>();

        estudiantes.put(1, "Juan");
        estudiantes.put(2, "Ana");
        estudiantes.put(3, "Pedro");
        estudiantes.put(4, "Maria");
        estudiantes.put(5, "Carlos");

        for(Integer codigo : estudiantes.keySet()) {

            System.out.println(
                    codigo + " -> " +
                    estudiantes.get(codigo));

        }

    }

}