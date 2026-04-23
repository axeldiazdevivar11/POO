package com.mycompany.maquinacafe;


/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author axeldiazdevivar
 */
public class Vasos 
{
    private String nombre;
    private int agua;
    private int cafe;
    private int azucar;
    private double precio;
    
    public Vasos (String nombre, int agua, int cafe, int azucar, double precio)
    {
        this.nombre = nombre;
        this.agua = agua;
        this.cafe = cafe;
        this.azucar = azucar;
        this.precio = precio;
    }
     
    public Vasos ()
    {

    }

    public String getNombre() 
    {
        return nombre;
    }

    public int getAgua() 
    {
        return agua;
    }

    public int getCafe() 
    {
        return cafe;
    }
    public int getAzucar() 
    {
        return azucar;
    }

    public double getPrecio() 
    {
        return precio;
    }
}
