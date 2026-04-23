package com.mycompany.rechumanos;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

import java.io.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class RecHumanos 
{
public static BufferedReader entrada =
new BufferedReader(new InputStreamReader(System.in));
 
    public static void main(String[] args) throws IOException
    {
 
        int categoria;
        int totalempleadosinhorasex = 0;
        int totalempleadosconhorasex = 0;
        int totalhorasextras = 0;
        double pagototalhorasex = 0;
        double pagototalhorastb = 0;
        int totalhorastrabajadas = 0;
        double nomina = 0;
        String numtelefonico;
        double sueldo = 0;
        double sueldohorasextra = 0;
        int horasextrastrabajadas;
        int horastrabajadas;
        LocalDate fechanacimiento;
        int cantidadempleados;
        String nombreempleado;
        Categoria categoriaempleado = null;
        
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        
        
        System.out.println("Por favor indique la cantidad de empleados a capturar en el programa: ");
        cantidadempleados = Integer.parseInt(entrada.readLine());
        
        ArrayList<Empleado> empleados = new ArrayList<Empleado>();
        
        ArrayList<Categoria> categorias = new ArrayList<Categoria>();
        
        Categoria datosV = new Categoria ("Ventas", 1, 100.00, 50.00);
        categorias.add(datosV);
        
        Categoria datosA = new Categoria ("Administrador", 2, 180.00, 100.00);
        categorias.add(datosA);
        
        Categoria datosG = new Categoria ("Gerente", 3, 250.00, 150.00);
        categorias.add(datosG);
        
        for (int i=0; i< cantidadempleados;i++) 
        {
            
        System.out.println("Por favor coloque el nombre: ");
        nombreempleado = (entrada.readLine());
        
        System.out.println("Por favor coloque el número telefónico: ");
        numtelefonico = (entrada.readLine());
        
        System.out.println("Por favor coloque su fecha de nacimiento: ");
        fechanacimiento = LocalDate.parse(entrada.readLine(), fmt);
        
        System.out.println("Por favor coloque las horas trabajadas: ");
        horasextrastrabajadas = Integer.parseInt(entrada.readLine());
        
        System.out.println("Por favor coloque las horas extras trabajadas: ");
        horastrabajadas = Integer.parseInt(entrada.readLine());

        System.out.println("Por favor eliga la categoria del trabajador \n\n 1. Ventas. \n 2. Administrador. \n 3. Gerente. ");
        categoria = Integer.parseInt(entrada.readLine());
        
        switch(categoria)
        {
            case 1 ->
            {
                sueldo = horastrabajadas * datosV.getSueldoBase(); 
                sueldohorasextra = horasextrastrabajadas * datosV.getPagohrExtra();
                categoriaempleado = datosV;      
            }
            case 2 ->
            {
                sueldo = horastrabajadas * datosA.getSueldoBase(); 
                sueldohorasextra = horasextrastrabajadas * datosA.getPagohrExtra();
                categoriaempleado = datosA;
            }
            case 3 ->
            {
                sueldo = horastrabajadas * datosG.getSueldoBase(); 
                sueldohorasextra = horasextrastrabajadas * datosG.getPagohrExtra();
                categoriaempleado = datosG;
            }
        }
        
        Persona datos = new Persona (nombreempleado, numtelefonico, fechanacimiento);
       
        
        Empleado empleado = new Empleado();
        empleado.persona = datos;
        empleado.categoria = categoriaempleado;
        empleado.setHorasTrabajadas(horastrabajadas);
        empleado.setHorasExtrastb(horasextrastrabajadas);
        empleado.setSueldoHrtb(sueldo);
        empleado.setSueldohrExtrastb(sueldohorasextra);
        
        empleados.add(empleado);

        }
        
        System.out.println("----- Reporte de nómina -----");
        System.out.println("Cantidad de empleados: " + cantidadempleados);
        
        for ( int i=0; i< empleados.size();i++) 
            {
             Empleado temporal = new Empleado();
             temporal = empleados.get(i);
             System.out.println(i + (".") + temporal.persona.getNombrePersona() + " Sueldo base: $" + temporal.categoria.getSueldoBase() + " Número de horas trabajadas: " + temporal.horastrabajadas +  " Número de horas extras: " + temporal.horasextrastb + " Pago neto: $" + (temporal.sueldohrtb + temporal.sueldohrextrastb) + ("\n")); 
             nomina= (temporal.sueldohrtb + temporal.sueldohrextrastb + nomina);
             
             pagototalhorastb= (temporal.sueldohrtb + pagototalhorastb);
             pagototalhorasex= (temporal.sueldohrextrastb + pagototalhorasex);
             totalhorastrabajadas= (temporal.horastrabajadas + totalhorastrabajadas);
             totalhorasextras= (temporal.horasextrastb + totalhorasextras);
             
             if(temporal.horasextrastb==0)
             {
                 totalempleadosinhorasex++;  
             }
             else
             {
                 totalempleadosconhorasex++;
             }
           
            }
        
        System.out.println("Pago total nómina: $" + nomina);
        System.out.println("Pago total de horas trabajadas: $" + pagototalhorastb);
        System.out.println("Pago total de horas extras: $" + pagototalhorasex);
        System.out.println("Total de horas laboradas: " + totalhorastrabajadas + (" horas."));
        System.out.println("Total de empleados con horas extra: " + totalempleadosconhorasex);
        System.out.println("Total de empleados sin horas extra: " + totalempleadosinhorasex);
        System.out.println("Total de horas extras laboradas: " + totalhorasextras + (" horas."));
        System.out.println("----- Fin del programa v1.1 -----");
    }
}
