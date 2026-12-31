package actividadesfinalesbucles;

//Solicita al usuario un número n y dibuja un triángulo de base y altura n formado por asteriscos.
import java.util.Scanner;

public class ActividadesFinalesBucles6 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Tamano n: ");
        int n = sc.nextInt();
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
            sc.close();
        }
    }

}
