package actividadesfinalesbucles;

//Realiza un programa que pida un número n y muestre cuántos números hay entre 1 y n que sean primos. Un número primo es aquel que solo es divisible entre 1 y él mismo. Ejemplo para n = 8:
import java.util.Scanner;

public class ActividadesFinalesBucles4 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;
        int contador = 0;
        System.out.print("Introduce n: ");
        n = sc.nextInt();
        for (int i = 2; i <= n; i++) {
            boolean primo = true;
            for (int j = 2; j < i; j++) {
                if (i % j == 0) {
                    primo = false;
                }
            }
            if (primo) {
                contador++;
            }
        }
        System.out.println("Hay " + contador + " numeros primos entre 1 y " + n);
        
        sc.close();
    }

}
