/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.rechumanos;

/**
 *
 * @author axeldiazdevivar
 */
public class Categoria 
{
    String nomcategoria;
    int clavecategoria;
    Double sueldobase;
    Double pagohrextra;
    
    public Categoria (String nomcategoriaempleado, int clavecategoriaempleado, Double sueldobaseempleado, Double pagohrextraempleado)
    {
        this.nomcategoria = nomcategoriaempleado;
        this.clavecategoria = clavecategoriaempleado;
        this.sueldobase = sueldobaseempleado;
        this.pagohrextra = pagohrextraempleado;
    }
    
    public String getNomCategoria() 
    {
        return nomcategoria;
    }
    
    public int getClaveCategoria() 
    {
        return clavecategoria;
    }
    
    public double getSueldoBase() 
    {
        return sueldobase;
    }
    
    public double getPagohrExtra() 
    {
        return pagohrextra;
    }
    
    public void setNomCategoria(String nomcategoria) 
    {
        this.nomcategoria = nomcategoria;
    }
    
    public void setClaveCategoria(int clavecategoria) 
    {
        this.clavecategoria = clavecategoria;
    }
    
    public void setSueldoBase(Double sueldobase) 
    {
        this.sueldobase = sueldobase;
    }
    
    public void setPagohrExtra(Double pagohrextra) 
    {
        this.pagohrextra = pagohrextra;
    }  
}
