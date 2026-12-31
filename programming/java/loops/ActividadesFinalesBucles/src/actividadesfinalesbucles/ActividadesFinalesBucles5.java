package actividadesfinalesbucles;

//Diseña una aplicación que dibuje el Triángulo de Pascal con n filas. Numerando filas y posiciones desde 0, el elemento situado en la posición m de la fila n se calcula mediante la fórmula:
import java.util.Scanner;

public class ActividadesFinalesBucles5 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int filas;
        int n;
        int m;

        System.out.print("Introduce el numero de filas: ");
        filas = sc.nextInt();
        for (n = 0; n < filas; n++) {
            for (m = 0; m <= n; m++) {
                long factorialN = 1;
                long factorialM = 1;
                long factorialResta = 1;
                for (int i = 1; i <= n; i++) {
                    factorialN = factorialN * i;
                }
                for (int i = 1; i <= m; i++) {
                    factorialM = factorialM * i;
                }
                for (int i = 1; i <= n - m; i++) {
                    factorialResta = factorialResta * i;
                }
                long elemento = factorialN / (factorialM * factorialResta);
                System.out.print(elemento + "   ");
            }
            System.out.println();
        }

        sc.close();
    }

}
