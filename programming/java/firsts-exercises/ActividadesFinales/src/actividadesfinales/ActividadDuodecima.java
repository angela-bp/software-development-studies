/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

package actividadesfinales;

import java.util.Scanner;

public class ActividadDuodecima {
//La FILA hace un concurso que gana quien lanza un papel, donde hay algoritmo dentro, más lejos. La longitud se mide en metros, con tantos decimales como se desee, pero el ranking solo se tiene en cuenta la longitud en centímetros (sin decimales). Lo que se pide es un programa que solicite la longitud en metros de un lanzamiento y muestr la parte entera correspondiente en centímetros.
   
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce la longitud de un lanzamiento (en metros): ");
        double metros = sc.nextDouble();
        int resultado = (int) (metros * 100);
        System.out.println("La longitud del lanzamiento es: " + resultado + " centimetros");
    sc.close();
    }
    
}
