/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Entidades;

/**
 *
 * @author Usuario
 */
public class JavaApplication1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Persona P1 = new Persona (20 , "Rubio" , "Josefina");
        String nombre = P1.getNombre();
        System.out.println(nombre);
        
        P1.hablar();
        
        
    }
    
}
