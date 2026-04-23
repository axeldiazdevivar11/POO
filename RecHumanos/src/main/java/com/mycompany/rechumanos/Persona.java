/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.rechumanos;

import java.time.LocalDate;

/**
 *
 * @author axeldiazdevivar
 */
public class Persona 
{
    
    private String nombrePersona;
    private String telefono;
    private LocalDate fechadenacimiento;
    
    
    public Persona (String nombreLocal, String telefonoLocal, LocalDate fechaLocal)
    {
        this.nombrePersona = nombreLocal;
        this.telefono = telefonoLocal;
        this.fechadenacimiento = fechaLocal;
    }
    
    public Persona (String nombreLocal, LocalDate fechaLocal){
        super();
        this.nombrePersona = nombreLocal;
        this.fechadenacimiento= fechaLocal;
    }
    
    //public abstract int nivelCorrer();//int cuantoCorre){
        //return cuantoCorre;

    public String getNombrePersona() {
        return nombrePersona;
    }

    public String getTelefonoPersona() {
        return telefono;
    }

    public LocalDate getFechadenacimientoPersona() {
        return fechadenacimiento;
    }
    
    public void setNombrePersona(String nombrePersona) {
        this.nombrePersona = nombrePersona;
    }

    public void setTelefonoPersona(String telefono) {
        this.telefono = telefono;
    }
    
    public void setFechadenacimiento( LocalDate fechadenacimiento){
        this.fechadenacimiento = fechadenacimiento;
    }
       
}

