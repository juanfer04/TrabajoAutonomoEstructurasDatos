package arreglos;

public class Ejercicio3 {

    public void iniciar() {

        int[] numeros = {5, 8, 10, 15};

        boolean encontrado = false;

        for(int i=0; i<numeros.length; i++) {

            if(numeros[i] == 10) {

                encontrado = true;
                break;

            }

        }

        if(encontrado) {

            System.out.println("El numero 10 fue encontrado");

        } else {

            System.out.println("El numero 10 no fue encontrado");

        }

    }

}