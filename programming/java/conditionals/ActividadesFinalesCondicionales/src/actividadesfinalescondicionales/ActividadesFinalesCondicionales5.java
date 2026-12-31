package actividadesfinalescondicionales;

//Escribe una aplicación que solicite por consola dos números reales que correspondan a la base y la altura de un triángulo. Debe mostrarse su área, comprobando que los números introducidos no son negativos.
import java.util.Scanner;

public class ActividadesFinalesCondicionales5 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double base;
        double altura;
        double area;

        System.out.print("Introduce la base del triangulo: ");
        base = sc.nextDouble();
        System.out.print("Introduce la altura del triangulo: ");
        altura = sc.nextDouble();
        if (base < 0 || altura < 0) {
            System.out.println("Error, los numeros son negativos");
        } else {
            area = (base * altura) / 2;
            System.out.println("El resultado del area del triangulo es: " + area);
        }
        sc.close();
    }

}
