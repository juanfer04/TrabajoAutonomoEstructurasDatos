package hashmap;

import java.util.HashMap;

public class Ejercicio4 {

    public void iniciar() {

        HashMap<String,Double> notas =
                new HashMap<>();

        notas.put("Juan", 4.5);
        notas.put("Ana", 3.2);
        notas.put("Pedro", 4.0);
        notas.put("Carlos", 2.8);

        for(String estudiante :
                notas.keySet()) {

            if(notas.get(estudiante) > 3.5) {

                System.out.println(
                        estudiante +
                        " -> " +
                        notas.get(estudiante));

            }

        }

    }

}