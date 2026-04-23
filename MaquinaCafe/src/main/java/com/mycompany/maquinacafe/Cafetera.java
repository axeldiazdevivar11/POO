package com.mycompany.maquinacafe;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author axeldiazdevivar
 */
public class Cafetera 
{
    int capacidadagua;
    int capacidadcafe;
    int capacidadazucar;
    
public Cafetera (int capacidadagua, int capacidadcafe, int capacidadazucar)
    {
        this.capacidadagua = capacidadagua;
        this.capacidadcafe= capacidadcafe;
        this.capacidadazucar= capacidadazucar;
    }
     
    public Cafetera ()
    {

    }

    public int getCapacidadagua() 
    {
        return capacidadagua;
    }

    public int getCapacidadcafe() 
    {
        return capacidadcafe;
    }

    public int getCapacidadazucar() 
    {
        return capacidadazucar;
    }
        public void setCapacidadagua(int capacidadagua) 
    {
        this.capacidadagua = capacidadagua;
    }
    
    public void setCapacidadcafe(int capacidadcafe) 
    {
        this.capacidadcafe = capacidadcafe;
    }
    
    public void setCapacidadazucar(int capacidadazucar) 
    {
        this.capacidadazucar = capacidadazucar;
    }  
}
