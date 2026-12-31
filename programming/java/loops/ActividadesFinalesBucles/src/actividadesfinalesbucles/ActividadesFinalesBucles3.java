package actividadesfinalesbucles;
// Escribe un programa que incremente la hora de un reloj. El usuario introducirá: la hora, los minutos, los segundos. La cantidad de segundos a incrementar. La aplicación mostrará la nueva hora resultante.

import java.util.Scanner;

public class ActividadesFinalesBucles3 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int hora;
        int minutos;
        int segundos;
        int incrementar;
        //Tal como lo he puesto, la hora, minutos y segundos se pueden introducir de forma individual o toda seguida con espacios, pero no he conseguido que se pueda escribir con dos puntos entre unos y otros, que es la forma que más me hubiera gustado.
        System.out.println("Introduce una hora con minutos y segundos: ");
        hora = sc.nextInt();
        minutos = sc.nextInt();
        segundos = sc.nextInt();
        System.out.println("Introduce los segundos que hay que incrementar: ");
        incrementar = sc.nextInt();

        int totalSegundos = hora * 3600 + minutos * 60 + segundos;
        totalSegundos = totalSegundos + incrementar;
        hora = (totalSegundos / 3600) % 24;
        minutos = (totalSegundos % 3600) / 60;
        segundos = totalSegundos % 60;

        System.out.println("La nueva hora es: " + hora + ":" + minutos + ":" + segundos);

        sc.close();
    }

}
