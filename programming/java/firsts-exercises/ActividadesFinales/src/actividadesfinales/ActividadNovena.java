/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package actividadesfinales;

import java.util.Scanner;

public class ActividadNovena {
    //Hay que crear una aplicación para un parque temático, que calcule el importe que hay que cobrar en taquilla por la compra de una serie de entradas.
    // Existen dos tipos de entrada: infantiles, que cuestan 15,50 €, y de adultos, que cuestan 20 €. En el caso de que el importe total sea igual o superior a 100 €, se aplicará automáticamente un bono descuento del 5 %.
       public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
           System.out.println("Introduce el numero de entradas infantiles: ");
           double infantiles = sc.nextDouble();
           System.out.println("Introduce el numero de entradas de adultos: ");
           double adultos = sc.nextDouble();
           
           double infantilesTotal = infantiles * 15.50;
           double adultosTotal = adultos * 20.0;
           double primerTotal = infantilesTotal + adultosTotal;
           
           if (primerTotal >= 100) {
               double descuentoTotal = primerTotal * 0.95;
               System.out.println("El total con decuento es: " + descuentoTotal);
            } else { 
               System.out.println("El total es: " + primerTotal);
           }
           
        
        sc.close();
    }
    
}
