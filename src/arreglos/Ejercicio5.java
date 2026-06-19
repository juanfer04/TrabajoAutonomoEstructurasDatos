package arreglos;

public class Ejercicio5 {

    public void iniciar() {

        int[] arreglo1 = {1,2,3,4};
        int[] arreglo2 = {5,6,7,8};

        int[] suma = new int[4];

        for(int i=0; i<arreglo1.length; i++) {

            suma[i] = arreglo1[i] + arreglo2[i];

        }

        System.out.println("Resultado:");

        for(int i=0; i<suma.length; i++) {

            System.out.println(suma[i]);

        }

    }

}