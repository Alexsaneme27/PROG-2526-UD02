/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package a01;

import java.util.Scanner;

/**
 *
 * @author Alejandro
 */
public class U02_A08 {
      public static void main(String[] args) {
        
        //Creamos el escáner
        Scanner sc = new Scanner(System.in);
        
        //pide un numero entero y lo muestra
        System.out.println("Introduce tu edad: ");
        int numero = sc.nextInt();
        
        boolean esMayor = numero >= 18;
        
        System.out.println(esMayor);
    }
}
