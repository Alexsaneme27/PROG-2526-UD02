/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package a01;

import java.util.Scanner;

public class U02_A02 {
    public static void main(String[] args) {
        
        //Creamos el escáner
        Scanner sc = new Scanner(System.in);
        
        //pide un numero entero y lo muestra
        System.out.println("Introduce un numero entero: ");
        int numero = sc.nextInt();
        System.out.println("Ha introducido: " + numero);
        
        //pide un numero con decimales y lo muestra
        System.out.println("Introduce un numero decimal: ");
        double decimal = sc.nextDouble();
        System.out.println("Ha introducido: " + decimal);
        
        //para limpiar el buffer
        sc.nextLine();
        
        //pide una cadena de caracteres
        System.out.println("Introduce una frase: ");
        String linea = sc.nextLine();
        System.out.println("Ha introducido: " + linea);
    }
}
