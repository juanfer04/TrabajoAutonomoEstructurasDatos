package hashmap;

import java.util.HashMap;

public class Ejercicio8 {

    public void iniciar() {

        HashMap<String,Double> materias =
                new HashMap<>();

        materias.put("Java", 4.5);
        materias.put("BasesDatos", 3.8);
        materias.put("HTML", 4.2);
        materias.put("JavaScript", 3.5);

        double suma = 0;

        for(String materia :
                materias.keySet()) {

            suma += materias.get(materia);

        }

        double promedio =
                suma / materias.size();

        System.out.println(
                "Promedio: " +
                promedio);

    }

}
