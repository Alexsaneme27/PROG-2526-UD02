/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package a01;



/**
 *
 * @author Alejandro
 */
public class U02_A05 {
    public static void main(String[] args) {
        
       //Declaro la variable short
       short num;
       num = 32767;
       
       //Muestra el valor maximo ya que es el que le hemos asignado
       System.out.println("num es: " + num);
       
       num = ++num;
       
       //Muestra el valor minimo ya que funciona de forma ciclica
       System.out.println("num es: " + num);
    }
}
