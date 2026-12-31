/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package actividadesfinales;

import java.util.Scanner;

public class ActividadOctava {
//Para un estudio de biología, se necesita una aplicación que proporcione lo siguiente:
    //▪El número de hormigas capturadas (6 patas). ▪ El número de arañas capturadas (8 patas). ▪ El número de cochinillas capturadas (14 patas). La aplicación debe mostrar el número total de patas.
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ha capturado el siguiente numero de hormigas: ");
        int hormigas = sc.nextInt();
        System.out.print("Ha capturado el siguiente numero de arañas: ");
        int arañas = sc.nextInt();
        System.out.print("Ha capturado el siguiente numero de cochinillas: ");
        int cochinillas = sc.nextInt();
        
        int hormigasResultado = hormigas * 6;
        int arañasResultado = arañas * 8;
        int cochinillasResultado = cochinillas * 14; 
        int total = hormigasResultado + arañasResultado + cochinillasResultado;
        
        System.out.println("El total de patas de los insectos es: " + total);
        
        sc.close();       
    }
    
}
