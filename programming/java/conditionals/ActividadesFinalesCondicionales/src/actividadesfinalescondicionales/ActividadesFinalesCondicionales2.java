package actividadesfinalescondicionales;

//El DNI consta de un entero de 8 dígitos seguido de una letra que se obtiene a partir del número de la siguiente forma: letra = número DNI módulo 22. Diseña una aplicación en la que, dado un número de DNI, calcule la letra que le corresponde. Observa que un número de 8 dígitos está dentro del rango del tipo int.
import java.util.Scanner;

public class ActividadesFinalesCondicionales2 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int resto;
        char letra;

        String letras = "TRWAGMYFPDXBNJZSQVHLCKE";
        System.out.println("Introduce tu DNI: ");
        int dni = sc.nextInt();

        if (dni >= 10000000 && dni <= 99999999) {

            resto = dni % 22;
            letra = letras.charAt(resto);
            //He buscado este módulo, porque no dejaba de darme números y al buscar un método para que el número de la operación no me equivalga a una letra de las que antes escribí y que ocupan un espacio, he dado con charAt, que nos permite obtener un carácter dentro de una cadena.
            System.out.println("La letra del DNI es: " + letra);

        } else {

            System.out.println("Error: el DNI debe tener 8 digitos.");

        }

        sc.close();
    }

}

