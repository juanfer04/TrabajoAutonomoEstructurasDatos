package hashmap;

import java.util.HashMap;
import java.util.Scanner;

public class Ejercicio7 {

    public void iniciar() {

        Scanner sc = new Scanner(System.in);

        HashMap<Integer,String> empleados =
                new HashMap<>();

        empleados.put(1001, "Juan");
        empleados.put(1002, "Ana");
        empleados.put(1003, "Pedro");

        System.out.print("Identificacion: ");
        int id = sc.nextInt();

        if(empleados.containsKey(id)) {

            System.out.println(
                    "Empleado: " +
                    empleados.get(id));

        } else {

            System.out.println(
                    "Empleado no encontrado");

        }
        
        sc.close();

    }

}