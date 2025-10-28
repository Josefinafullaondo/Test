package Entidades;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Usuario
 */
public class Persona {
    private int edad;
    private String ColorDePelo;
    private String Nombre; 

    public Persona(int edad, String ColorDePelo , String Nombre)
    {
        this.edad = edad;
        this.ColorDePelo = ColorDePelo;
        this.Nombre = Nombre;      
    }
    void hablar()
    {
        System.out.println("Hola Mundo: \n Mi nombre es " + this.getNombre() + "\n Mi color de pelo es " + this.getColorDePelo() + "\n Mi edad es " + this.getEdad() );
    }

    public String getNombre() {
        return this.Nombre;
    }

    public int getEdad() {
        return this.edad;
    }

    public String getColorDePelo() {
        return this.ColorDePelo;
    }
}
