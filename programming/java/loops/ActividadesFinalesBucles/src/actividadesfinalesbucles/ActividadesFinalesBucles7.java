package actividadesfinalesbucles;

import java.util.Scanner;
public class ActividadesFinalesBucles7 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a;
        int b;
        int divisor;
        System.out.print("Introduce un numero a: ");
        a = sc.nextInt();
        System.out.print("Introduce un numero b: ");
        b = sc.nextInt();
        if (a < b) {
            divisor = a;
        } else {
            divisor = b;
        }
        while (a % divisor != 0 || b % divisor != 0) {
            divisor--;
        }
        System.out.println("El maximo comun divisor es: " + divisor);
      
        sc.close();
    }
    
}
