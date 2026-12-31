package actividadesfinalescondicionales;
import java.util.Scanner;

//Escribe una aplicación que solicite al usuario un número comprendido entre 0 y 9999. La aplicación tendrá que indicar si el número introducido es capicúa.

public class ActividadesFinalesCondicionales {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Inserte un numero entre 0 y 999: ");
        int numero = sc.nextInt();
        int original;
        int invertido = 0;
        int digito;
        original = numero;

        if (numero >= 0 && numero <= 999) {

            while (numero > 0) {

                digito = numero % 10;
                invertido = invertido * 10 + digito;
                numero = numero / 10;

            }

            if (original == invertido) {
                System.out.println("El numero es capicua.");
            } else {
                System.out.println("El numero no es capicua.");
            }

        } else {
            System.out.println("ERROR: El numero debe estar entre 0 y 999.");
        }
        sc.close();
    }

}

