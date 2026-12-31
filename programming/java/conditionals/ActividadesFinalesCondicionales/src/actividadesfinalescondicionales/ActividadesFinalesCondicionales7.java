package actividadesfinalescondicionales;

//Realiza el «juego de la suma»: aparecen dos números aleatorios entre 1 y 99 y el usuario debe sumarlos. La aplicación indicará si el resultado es correcto o incorrecto.
import java.util.Scanner;

public class ActividadesFinalesCondicionales7 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numero1;
        int numero2;
        int resultado;

        //He añadido que al número aleatorio que genere se le sume 1, para que esté dentro de los límites de 1-99, si no por ejemplo nos podría dar un 0, pero sumándole 1, ya empieza en éste, mientras que el límite siempre será 99.
        numero1 = (int) (Math.random() * 99) + 1;
        numero2 = (int) (Math.random() * 99) + 1;

        int suma = numero1 + numero2;
        System.out.println("Cuanto es " + numero1 + " + " + numero2 + "?");

        System.out.print("Introduce tu respuesta: ");
        resultado = sc.nextInt();

        if (resultado == suma) {
            System.out.println("Correcto!");
        } else {
            System.out.println("Incorrecto!");
        }

        sc.close();
    }
}
