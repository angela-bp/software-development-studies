package actividadesfinalescondicionales;

//En una granja se compra diariamente una cantidad (comidaDiaria) de comida para los animales. El número de animales que alimentar (todos de la misma especie) es numAnimales y sabemos que cada animal come una media de kilosPorAnimal. Diseña un programa que solicite al usuario los valores anteriores y determine si disponemos de alimento suficiente para cada animal. En caso negativo, ha de calcular cuál es la ración que corresponde a cada uno de los animales. Nota: evitar divisiones por cero.
import java.util.Scanner;

public class ActividadesFinalesCondicionales3 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double comidaDiaria;
        int numAnimales;
        double kilosPorAnimal;
        double racion;

        System.out.print("Introduce los kilos de comida: ");
        comidaDiaria = sc.nextDouble();
        System.out.print("Introduce el numero de animales: ");
        numAnimales = sc.nextInt();
        System.out.print("Introduce los kilos que come cada animal: ");
        kilosPorAnimal = sc.nextDouble();

        if (comidaDiaria < 0 || numAnimales < 0 || kilosPorAnimal < 0) {

            System.out.println("Error: los valores no pueden ser negativos.");

        } else if (numAnimales == 0) {

            System.out.println("No hay animales que alimentar.");
            //Primero he comprobado que los valores que se han introducido no sean negativos o erroneos para dar la respuesta y que de ser menor de lo que se necesita, que haga entonces el calculo de lo que haría falta.
        } else {

            double comidaNecesaria = numAnimales * kilosPorAnimal;

            if (comidaDiaria >= comidaNecesaria) {

                System.out.println("Tenemos comida suficiente para todos los animales.");

            } else {

                racion = comidaDiaria / numAnimales;

                System.out.println("No tenemos comida suficiente.");
                System.out.println("La racion para cada animal sera de: " + racion + " kg.");

            }
        }

        sc.close();
    }
}

