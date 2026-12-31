package actividadesfinalescondicionales;

//Crea una aplicación que solicite al usuario cuántos grados tiene un ángulo y muestre su equivalente en radianes. Si el ángulo no está en el rango de 0° a 360°, debe transformarse a dicho rango. Nota: el operador módulo ayuda a convertir un ángulo a su equivalente entre 0° y 360°.
import java.util.Scanner;

public class ActividadesFinalesCondicionales9 {

    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        double grados;
        double radianes;
        
        System.out.print("Introduce un angulo en grados: ");
        grados = sc.nextDouble();
        if (grados < 0 || grados > 360) {
            grados = ((grados % 360) + 360) % 360;
        }
        radianes = grados * Math.PI / 180;
        //He buscado una variante para calcular el numero Pi, y que así me dé un resultado más acertado, en lugar de usar el número.
        System.out.println("Angulo en grados: " + grados);
        System.out.println("Angulo en radianes: " + radianes);
        
        sc.close();
    }

}

