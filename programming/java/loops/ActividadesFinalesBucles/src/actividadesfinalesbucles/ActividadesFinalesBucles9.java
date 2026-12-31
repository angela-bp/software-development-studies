package actividadesfinalesbucles;

//Calcula la raíz cuadrada aproximada de un número natural mediante aproximaciones sucesivas. Si el resultado no es exacto, muestra el resto obtenido.
import java.util.Scanner;

public class ActividadesFinalesBucles9 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numero;
        int raiz = 0;
        int resto;
        System.out.print("Introduce un numero natural: ");
        numero = sc.nextInt();
        while ((raiz + 1) * (raiz + 1) <= numero) {
            raiz++;
        }
        resto = numero - (raiz * raiz);
        System.out.println("Raiz aproximada: " + raiz);
        System.out.println("Resto: " + resto);
        sc.close();
    }

}
