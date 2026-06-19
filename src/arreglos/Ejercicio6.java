package arreglos;

public class Ejercicio6 {

    public void iniciar() {

        int[] arreglo1 = {1,2,3,4};
        int[] arreglo2 = {5,6,7,8};

        int[] multiplicacion = new int[4];

        for(int i=0; i<arreglo1.length; i++) {

            multiplicacion[i] =
                    arreglo1[i] * arreglo2[i];

        }

        System.out.println("Resultado:");

        for(int i=0; i<multiplicacion.length; i++) {

            System.out.println(multiplicacion[i]);

        }

    }

}