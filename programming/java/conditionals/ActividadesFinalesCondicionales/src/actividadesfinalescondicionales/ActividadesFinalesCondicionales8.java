package actividadesfinalescondicionales;

//Modifica la actividad 7 para que no solo se generen dos números aleatorios, sino también la operación que debe realizar el jugador: suma, resta o multiplicación.
import java.util.Scanner;

public class ActividadesFinalesCondicionales8 {

    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        int numero1;
        int numero2;
        int operacion;
        int resultado = 0;
        int respuesta;
        
        numero1 = (int) (Math.random() * 99) + 1;
        numero2 = (int) (Math.random() * 99) + 1;
        operacion = (int)(Math.random() * 3) + 1;

        switch (operacion) {
            
            case 1:
                resultado = numero1 + numero2;
                System.out.println("Cuanto es " + numero1 + " + " + numero2 + "?");
                break;
                
            case 2:
                resultado = numero1 - numero2;
                System.out.println("Cuanto es " + numero1 + " - " + numero2 + "?");
                break;
                
            case 3:
                resultado = numero1 * numero2;
                System.out.println("Cuanto es " + numero1 + " * " + numero2 + "?");
                break;
        }

        System.out.print("Introduce tu respuesta: ");
        respuesta = sc.nextInt();

        if (respuesta == resultado) {
            System.out.println("Correcto!");
        } else {
            System.out.println("Incorrecto!");
            System.out.println("El resultado correcto era: " + resultado);
            //He añadido un paso más, en el que si no se acierta con la respuesta, te dé el resultado.
        }
        
        sc.close();
    }
    
}

