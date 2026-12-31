package actividadesfinalesbucles;

//Escribe un programa que solicite al usuario las distintas cantidades de dinero de las que dispone. Por ejemplo: dinero en el banco, en una hucha, en un cajón y en los bolsillos. La aplicación mostrará la suma total del dinero disponible. El usuario indicará que no desea introducir más cantidades escribiendo 0.
import java.util.Scanner;
public class ActividadesFinalesBucles10 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int cantidad;
        int total = 0;
        
        System.out.print("Introduce una cantidad de dinero (0 para terminar): ");
        cantidad = sc.nextInt();
        while (cantidad != 0) {
            total = total + cantidad;
            System.out.print("Introduce otra cantidad: ");
            cantidad = sc.nextInt();
        }
        System.out.println("El total disponible es: " + total);
        sc.close();
    }
    
}
