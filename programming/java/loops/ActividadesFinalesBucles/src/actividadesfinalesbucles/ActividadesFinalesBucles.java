package actividadesfinalesbucles;

//Realiza un programa que convierta un número decimal en su representación binaria. Debes tener en cuenta que se desconoce cuántas cifras tendrá el número que introduce el usuario, por lo que el programa deberá adaptarse dinámicamente. Por simplicidad, el número binario se mostrará con un dígito por línea, empezando por el menos significativo.
import java.util.Scanner;

public class ActividadesFinalesBucles {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce un numero decimal: ");
        int decimal = sc.nextInt();
        if (decimal < 0) {
            System.out.println("Error: introduce un numero positivo.");
        } else {

            if (decimal == 0) {
                System.out.println(0);
            } else {
                while (decimal > 0) {
                    int resto = decimal % 2;
                    System.out.println(resto);
                    decimal = decimal / 2;
                }
            }
        }

        sc.close();
    }

}
