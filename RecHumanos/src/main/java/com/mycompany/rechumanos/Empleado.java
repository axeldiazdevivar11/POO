/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.rechumanos;

/**
 *
 * @author axeldiazdevivar
 */
public class Empleado 
{
    public Persona persona;
    public Categoria categoria;
    
    int horastrabajadas;
    int horasextrastb;
    Double sueldohrtb;
    Double sueldohrextrastb;
    
    public Empleado ()
    {

    }
    
    public int getHorasTrabajadas() 
    {
        return horastrabajadas;
    }
    
    public int getHorasExtrastb() 
    {
        return horasextrastb;
    }
    
    public double getSueldoHrtb() 
    {
        return sueldohrtb;
    }
    
    public double getSueldohrExtrastb() 
    {
        return sueldohrextrastb;
    }
    
    public void setHorasTrabajadas(int horastrabajadas) 
    {
        this.horastrabajadas = horastrabajadas;
    }
    
    public void setHorasExtrastb(int horasextrastb) 
    {
        this.horasextrastb = horasextrastb;
    }
    
    public void setSueldoHrtb(Double sueldohrtb) 
    {
        this.sueldohrtb = sueldohrtb;
    }
    
    public void setSueldohrExtrastb(Double sueldohrextrastb) 
    {
        this.sueldohrextrastb = sueldohrextrastb;
    }  
}
