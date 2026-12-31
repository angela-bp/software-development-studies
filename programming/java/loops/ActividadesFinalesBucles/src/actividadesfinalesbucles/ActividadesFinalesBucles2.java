package actividadesfinalesbucles;

//Modifica la actividad anterior para que el usuario pueda introducir un número en binario y el programa muestre su conversión a decimal.
import java.util.Scanner;

public class ActividadesFinalesBucles2 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce un número binario: ");
        int numero = sc.nextInt();
        int decimal = 0;
        int potencia = 1;
        if (numero < 0) {
            System.out.println("Error: introduce un número positivo.");
        } else {
            while (numero > 0) {
                int digito = numero % 10;
                if (digito == 0 || digito == 1) {
                    decimal = decimal + (digito * potencia);
                    potencia = potencia * 2;
                    numero = numero / 10;
                } else {
                    System.out.println("Error: el número no es binario.");
                    numero = 0;
                    decimal = -1;
                }
            }
            if (decimal != -1) {
                System.out.println("El número decimal es: " + decimal);
            }
        }
        sc.close();
    }

}
