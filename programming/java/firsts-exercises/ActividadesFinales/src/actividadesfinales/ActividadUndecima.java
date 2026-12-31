/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package actividadesfinales;

import java.util.Scanner;

public class ActividadUndecima {
 // Pide dos números al usuario: a y b. Deberá mostrarse true si ambos números son iguales y false en caso contrario.
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce el numero a: ");
        double a = sc.nextDouble ();
        System.out.print("Introduce el numero b: ");
        double b = sc.nextDouble ();
        
        if (a == b) {
            System.out.println("Es el mismo numero. ");
        } else {
            System.out.println("Los numeros son diferentes. ");
        }
        
        sc.close();
    }
    
}
