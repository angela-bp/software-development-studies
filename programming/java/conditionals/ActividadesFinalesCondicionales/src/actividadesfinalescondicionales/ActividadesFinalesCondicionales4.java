package actividadesfinalescondicionales;

//Escribe un programa que solicite al usuario un número comprendido entre 1 y 99. El programa debe mostrarlo con letras. Ejemplo: 56 → «cincuenta y seis».
import java.util.Scanner;

public class ActividadesFinalesCondicionales4 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numero;
        int decenas;
        int unidades;

        //En lugar de poner muchas condiciones para los números he buscado otro método, y lo que he hecho es guardar las palabras en arrays, que nos permite guardar varios datos mientras sean del mismo tipo dentro de un única variable.
        String[] especiales = {
            "diez", "once", "doce", "trece", "catorce",
            "quince", "dieciseis", "diecisiete", "dieciocho",
            "diecinueve"
        };

        String[] decenasTexto = {
            "", "", "veinte", "treinta", "cuarenta",
            "cincuenta", "sesenta", "setenta", "ochenta",
            "noventa"
        };

        String[] unidadesTexto = {
            "", "uno", "dos", "tres", "cuatro",
            "cinco", "seis", "siete", "ocho", "nueve"
        };

        System.out.print("Introduce un numero entre 1 y 99: ");
        numero = sc.nextInt();
        if (numero < 1 || numero > 99) {
            System.out.println("Error: el numero debe estar entre 1 y 99.");
        } else if (numero < 10) {
            System.out.println(unidadesTexto[numero]);
        } else if (numero < 20) {
            System.out.println(especiales[numero - 10]);
            //Utilizo esta operación porque el número 10 debe consultar la posición 0, el 11 la posición 1 y así sucesivamente.
        } else if (numero < 30) {
            if (numero == 20) {
                System.out.println("veinte");
            } else {
                System.out.println("veinti" + unidadesTexto[numero % 10]);
            }
        } else {
            decenas = numero / 10;
            unidades = numero % 10;
            if (unidades == 0) {
                System.out.println(decenasTexto[decenas]);
            } else {
                System.out.println(decenasTexto[decenas] + " y " + unidadesTexto[unidades]);
            }
        }
        sc.close();
    }

}

