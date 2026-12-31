
package actividadesfinalescondicionales;

//Utiliza el operador ternario para calcular el valor absoluto de un número introducido por teclado.
import java.util.Scanner;

public class ActividadesFinalesCondicionales6 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double numero; 
        double absoluto;
        System.out.print("Introduce un numero: ");
        numero = sc.nextDouble();
        
        absoluto = (numero < 0) ? -numero : numero;
        System.out.println("El numero absoluto es: " + absoluto);
    
        sc.close();
    }
    
}

