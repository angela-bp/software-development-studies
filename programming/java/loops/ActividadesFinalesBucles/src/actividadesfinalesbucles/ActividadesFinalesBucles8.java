package actividadesfinalesbucles;

//De forma similar a la actividad anterior, implementa un algoritmo que calcule el mínimo común múltiplo de dos números dados.
import java.util.Scanner;
public class ActividadesFinalesBucles8 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a;
        int b;
        int multiplo;
        System.out.print("Introduce un numero a: ");
        a = sc.nextInt();
        System.out.print("Introduce un numero b: ");
        b = sc.nextInt();
        if (a > b) {
            multiplo = a;
        } else {
            multiplo = b;
        }
        while (multiplo % a != 0 || multiplo % b != 0) {
            multiplo++;
        }
        System.out.println("El minimo comun multiplo es: " + multiplo);
        sc.close();
    }
    
}
