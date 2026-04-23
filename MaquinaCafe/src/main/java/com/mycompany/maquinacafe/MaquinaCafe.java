/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.maquinacafe;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;

/**
 *
 * @author axeldiazdevivar
 */
public class MaquinaCafe 
{
public static BufferedReader entrada =
new BufferedReader(new InputStreamReader(System.in));


    public static void main(String[] args) throws IOException
    {
        int opcion;
        double pagar;
        int cafeextra;
        double pagado;
        int vasoscafe;
        int opcioninsumos;
        double importetotal = 0;
        
        ArrayList<Vasos> tipodevasos = new ArrayList<Vasos>();
        
        ArrayList<Vasos> vasosvendidos = new ArrayList<Vasos>();
        
        
        Vasos vaso1 = new Vasos ("Vaso de café pequeño sin azúcar (120 ml)", 120, 15, 0, 10.50);
        tipodevasos.add(vaso1);
        
        Vasos vaso2 = new Vasos ("Vaso de café pequeño con azúcar (120 ml)", 120, 15, 10, 14.50);
        tipodevasos.add(vaso2);
        
        Vasos vaso3 = new Vasos ("Vaso de café mediano con azúcar (220 ml)", 220, 20, 15, 24.50);
        tipodevasos.add(vaso3);
        
        Vasos vaso4 = new Vasos ("Vaso de café mediano sin azúcar (220 ml)", 220, 20, 0, 34.50);
        tipodevasos.add(vaso4);
        
        Vasos vaso5 = new Vasos ("Vaso de café grande con azúcar (320 ml)", 320, 25, 20, 34.50);
        tipodevasos.add(vaso5);
        
        Vasos vaso6 = new Vasos ("Vaso de café grande sin azúcar (320 ml)", 320, 25, 0, 39.50);
        tipodevasos.add(vaso6);
        
        Cafetera capacidades = new Cafetera ( 3000, 2000 ,  2000);

        System.out.println("----- !Bienvenido a la maquina de cafe! -----");
        System.out.println("¿Cuantos vasos de cafe desea comprar?");
        vasoscafe = Integer.parseInt(entrada.readLine());
        
        for (int i = 0; i < vasoscafe; i++)
        {
             System.out.println("\n Por favor teclee el numero de opcion deseada: \n 1. Vaso de café pequeño sin azúcar (120 ml): $10.50\n 2. Vaso de café pequeño con azúcar (120 ml): $14.50  \n 3. Vaso de café mediano con azúcar (220 ml): $24.50 \n 4. Vaso de café mediano sin azúcar (220 ml): $34.50 \n 5. Vaso de café grande con azúcar (320 ml): $34.50 \n 6. Vaso de café grande sin azúcar (320 ml): $39.50 \n");
             opcion = Integer.parseInt(entrada.readLine());
             
             switch (opcion)
             {
                 
                 case 1 -> 
                 {
                     System.out.println(vaso1.getNombre());
                   
                     
                     if ((capacidades.getCapacidadcafe() - vaso1.getCafe()>=0)&&((capacidades.getCapacidadagua()- vaso1.getAgua())>=0)&&((capacidades.getCapacidadazucar()- vaso1.getAzucar())>=0))
                     {
                         capacidades.setCapacidadcafe(capacidades.getCapacidadcafe() - vaso1.getCafe());
                         capacidades.setCapacidadagua(capacidades.getCapacidadagua()- vaso1.getAgua());
                         capacidades.setCapacidadazucar(capacidades.getCapacidadazucar()- vaso1.getAzucar());
                         
                         pagado = 0;
                         pagar = vaso1.getPrecio();
                         System.out.println("La cantidad a pagar es de: $" + vaso1.getPrecio());
                         do
                         {
                             System.out.println("Ingrese la moneda $10, $5, $2 y $1 ");
                             pagado = Float.parseFloat(entrada.readLine()) + pagado;
                         } while (pagado < pagar); 

                         if(pagado==pagar)
                         { 
                             System.out.println("\n!Gracias por su compra!\n");
                         }       
                         else
                         {
                             System.out.println("Su cambio es de: " + (pagado - pagar));
                         }


                         vasosvendidos.add(vaso1);     
                         System.out.println("La capacidad de cafe actual es de " + capacidades.getCapacidadcafe() + " gramos");
                         System.out.println("La capacidad de azucar actual es de " + capacidades.getCapacidadazucar()+ " gramos");
                         System.out.println("La capacidad de agua actual es de " + capacidades.getCapacidadagua()+ " litros");
                         
                     }     
                     else
                     {
                         System.out.println("Lo siento , no hay insumos.");
                         System.out.println("¿Desea agregar cafe? \n\n 1. Si. \n 2. No.");
                         opcioninsumos = Integer.parseInt(entrada.readLine());
                         
                         if(opcioninsumos == 1)
                         {
                             System.out.println("¿Cuantos gramos de cafe desea agregar?");
                             cafeextra = Integer.parseInt(entrada.readLine());
                             
                             if ((capacidades.getCapacidadcafe() + cafeextra) <= 2000)
                             {
                                 capacidades.setCapacidadcafe(capacidades.getCapacidadcafe() + cafeextra);
                                 System.out.println("La capacidad actual de cafe es de: " + capacidades.getCapacidadcafe());
                                 
                             }
                             else
                             {
                                 System.out.println("Lo siento, no es posible agregar mas gramos por que rebasa la capacidad de 2000");
                             }
                         }
 
                     }

                 }
                 
                 case 2 ->
                 {
                     System.out.println(vaso2.getNombre());
                   
                     
                     if ((capacidades.getCapacidadcafe() - vaso2.getCafe()>=0)&&((capacidades.getCapacidadagua()- vaso2.getAgua())>=0)&&((capacidades.getCapacidadazucar()- vaso2.getAzucar())>=0))
                     {
                         capacidades.setCapacidadcafe(capacidades.getCapacidadcafe() - vaso2.getCafe());
                         capacidades.setCapacidadagua(capacidades.getCapacidadagua()- vaso2.getAgua());
                         capacidades.setCapacidadazucar(capacidades.getCapacidadazucar()- vaso2.getAzucar());
                         
                         pagado = 0;
                         pagar = vaso2.getPrecio();
                         System.out.println("La cantidad a pagar es de: $" + vaso2.getPrecio());
                         do
                         {
                             System.out.println("Ingrese la moneda $10, $5, $2 y $1 ");
                             pagado = Float.parseFloat(entrada.readLine()) + pagado;
                         } while (pagado < pagar); 

                         if(pagado==pagar)
                         { 
                             System.out.println("\n!Gracias por su compra!\n");
                         }       
                         else
                         {
                             System.out.println("Su cambio es de: " + (pagado - pagar));
                         }


                         vasosvendidos.add(vaso2);     
                         System.out.println("La capacidad de cafe actual es de " + capacidades.getCapacidadcafe() + " gramos");
                         System.out.println("La capacidad de azucar actual es de " + capacidades.getCapacidadazucar()+ " gramos");
                         System.out.println("La capacidad de agua actual es de " + capacidades.getCapacidadagua()+ " litros");
                         
                     }     
                     else
                     {
                         System.out.println("Lo siento , no hay insumos.");
                         System.out.println("¿Desea agregar insumos? \n\n 1. Si. \n 2. No.");
                         opcioninsumos = Integer.parseInt(entrada.readLine());
                         
                         if(opcioninsumos == 1)
                         {
                             System.out.println("¿Cuantos gramos de cafe desea agregar?");
                             cafeextra = Integer.parseInt(entrada.readLine());
                             
                             if ((capacidades.getCapacidadcafe() + cafeextra) <= 2000)
                             {
                                 capacidades.setCapacidadcafe(capacidades.getCapacidadcafe() + cafeextra);
                                 System.out.println("La capacidad actual de cafe es de: " + capacidades.getCapacidadcafe());
                                 
                             }
                             else
                             {
                                 System.out.println("Lo siento, no es posible agregar mas gramos por que rebasa la capacidad de 2000");
                             }
                         }
 
                         
                     }

                 }
                 case 3 ->
                 {
                     System.out.println(vaso3.getNombre());
                   
                     
                     if ((capacidades.getCapacidadcafe() - vaso3.getCafe()>=0)&&((capacidades.getCapacidadagua()- vaso3.getAgua())>=0)&&((capacidades.getCapacidadazucar()- vaso3.getAzucar())>=0))
                     {
                         capacidades.setCapacidadcafe(capacidades.getCapacidadcafe() - vaso3.getCafe());
                         capacidades.setCapacidadagua(capacidades.getCapacidadagua()- vaso3.getAgua());
                         capacidades.setCapacidadazucar(capacidades.getCapacidadazucar()- vaso3.getAzucar());
                         
                         pagado = 0;
                         pagar = vaso3.getPrecio();
                         System.out.println("La cantidad a pagar es de: $" + vaso3.getPrecio());
                         do
                         {
                             System.out.println("Ingrese la moneda $10, $5, $2 y $1 ");
                             pagado = Float.parseFloat(entrada.readLine()) + pagado;
                         } while (pagado < pagar); 

                         if(pagado==pagar)
                         { 
                             System.out.println("\n!Gracias por su compra!\n");
                         }       
                         else
                         {
                             System.out.println("Su cambio es de: " + (pagado - pagar));
                         }


                         vasosvendidos.add(vaso3);     
                         System.out.println("La capacidad de cafe actual es de " + capacidades.getCapacidadcafe() + " gramos");
                         System.out.println("La capacidad de azucar actual es de " + capacidades.getCapacidadazucar()+ " gramos");
                         System.out.println("La capacidad de agua actual es de " + capacidades.getCapacidadagua()+ " litros");
                         
                     }     
                     else
                     {
                         System.out.println("Lo siento , no hay insumos.");
                         System.out.println("¿Desea agregar insumos? \n\n 1. Si. \n 2. No.");
                         opcioninsumos = Integer.parseInt(entrada.readLine());
                         
                         if(opcioninsumos == 1)
                         {
                             System.out.println("¿Cuantos gramos de cafe desea agregar?");
                             cafeextra = Integer.parseInt(entrada.readLine());
                             
                             if ((capacidades.getCapacidadcafe() + cafeextra) <= 2000)
                             {
                                 capacidades.setCapacidadcafe(capacidades.getCapacidadcafe() + cafeextra);
                                 System.out.println("La capacidad actual de cafe es de: " + capacidades.getCapacidadcafe());
                                 
                             }
                             else
                             {
                                 System.out.println("Lo siento, no es posible agregar mas gramos por que rebasa la capacidad de 2000");
                             }
                         }
 
                         
                     }

                 }
                 case 4 ->
                {
                     System.out.println(vaso4.getNombre());
                   
                     
                     if ((capacidades.getCapacidadcafe() - vaso4.getCafe()>=0)&&((capacidades.getCapacidadagua()- vaso4.getAgua())>=0)&&((capacidades.getCapacidadazucar()- vaso4.getAzucar())>=0))
                     {
                         capacidades.setCapacidadcafe(capacidades.getCapacidadcafe() - vaso4.getCafe());
                         capacidades.setCapacidadagua(capacidades.getCapacidadagua()- vaso4.getAgua());
                         capacidades.setCapacidadazucar(capacidades.getCapacidadazucar()- vaso4.getAzucar());
                         
                         pagado = 0;
                         pagar = vaso4.getPrecio();
                         System.out.println("La cantidad a pagar es de: $" + vaso4.getPrecio());
                         do
                         {
                             System.out.println("Ingrese la moneda $10, $5, $2 y $1 ");
                             pagado = Float.parseFloat(entrada.readLine()) + pagado;
                         } while (pagado < pagar); 

                         if(pagado==pagar)
                         { 
                             System.out.println("\n!Gracias por su compra!\n");
                         }       
                         else
                         {
                             System.out.println("Su cambio es de: " + (pagado - pagar));
                         }


                         vasosvendidos.add(vaso4);     
                         System.out.println("La capacidad de cafe actual es de " + capacidades.getCapacidadcafe() + " gramos");
                         System.out.println("La capacidad de azucar actual es de " + capacidades.getCapacidadazucar()+ " gramos");
                         System.out.println("La capacidad de agua actual es de " + capacidades.getCapacidadagua()+ " litros");
                         
                     }     
                     else
                     {
                         System.out.println("Lo siento , no hay insumos.");
                         System.out.println("¿Desea agregar insumos? \n\n 1. Si. \n 2. No.");
                         opcioninsumos = Integer.parseInt(entrada.readLine());
                         
                         if(opcioninsumos == 1)
                         {
                             System.out.println("¿Cuantos gramos de cafe desea agregar?");
                             cafeextra = Integer.parseInt(entrada.readLine());
                             
                             if ((capacidades.getCapacidadcafe() + cafeextra) <= 2000)
                             {
                                 capacidades.setCapacidadcafe(capacidades.getCapacidadcafe() + cafeextra);
                                 System.out.println("La capacidad actual de cafe es de: " + capacidades.getCapacidadcafe());
                                 
                             }
                             else
                             {
                                 System.out.println("Lo siento, no es posible agregar mas gramos por que rebasa la capacidad de 2000");
                             }
                         }
 
                         
                     }

                 }
                 case 5 ->
                 {
                     System.out.println(vaso5.getNombre());
                   
                     
                     if ((capacidades.getCapacidadcafe() - vaso5.getCafe()>=0)&&((capacidades.getCapacidadagua()- vaso5.getAgua())>=0)&&((capacidades.getCapacidadazucar()- vaso5.getAzucar())>=0))
                     {
                         capacidades.setCapacidadcafe(capacidades.getCapacidadcafe() - vaso5.getCafe());
                         capacidades.setCapacidadagua(capacidades.getCapacidadagua()- vaso5.getAgua());
                         capacidades.setCapacidadazucar(capacidades.getCapacidadazucar()- vaso5.getAzucar());
                         
                         pagado = 0;
                         pagar = vaso5.getPrecio();
                         System.out.println("La cantidad a pagar es de: $" + vaso5.getPrecio());
                         do
                         {
                             System.out.println("Ingrese la moneda $10, $5, $2 y $1 ");
                             pagado = Float.parseFloat(entrada.readLine()) + pagado;
                         } while (pagado < pagar); 

                         if(pagado==pagar)
                         { 
                             System.out.println("\n!Gracias por su compra!\n");
                         }       
                         else
                         {
                             System.out.println("Su cambio es de: " + (pagado - pagar));
                         }


                         vasosvendidos.add(vaso5);     
                         System.out.println("La capacidad de cafe actual es de " + capacidades.getCapacidadcafe() + " gramos");
                         System.out.println("La capacidad de azucar actual es de " + capacidades.getCapacidadazucar()+ " gramos");
                         System.out.println("La capacidad de agua actual es de " + capacidades.getCapacidadagua()+ " litros");
                         
                     }     
                     else
                     {
                         System.out.println("Lo siento , no hay insumos.");
                         System.out.println("¿Desea agregar insumos? \n\n 1. Si. \n 2. No.");
                         opcioninsumos = Integer.parseInt(entrada.readLine());
                         
                         if(opcioninsumos == 1)
                         {
                             System.out.println("¿Cuantos gramos de cafe desea agregar?");
                             cafeextra = Integer.parseInt(entrada.readLine());
                             
                             if ((capacidades.getCapacidadcafe() + cafeextra) <= 2000)
                             {
                                 capacidades.setCapacidadcafe(capacidades.getCapacidadcafe() + cafeextra);
                                 System.out.println("La capacidad actual de cafe es de: " + capacidades.getCapacidadcafe());
                                 
                             }
                             else
                             {
                                 System.out.println("Lo siento, no es posible agregar mas gramos por que rebasa la capacidad de 2000");
                             }
                         }
 
                         
                     }

                 }
                 case 6 ->
                 {
                     System.out.println(vaso6.getNombre());
                   
                     
                     if ((capacidades.getCapacidadcafe() - vaso6.getCafe()>=0)&&((capacidades.getCapacidadagua()- vaso6.getAgua())>=0)&&((capacidades.getCapacidadazucar()- vaso6.getAzucar())>=0))
                     {
                         capacidades.setCapacidadcafe(capacidades.getCapacidadcafe() - vaso6.getCafe());
                         capacidades.setCapacidadagua(capacidades.getCapacidadagua()- vaso6.getAgua());
                         capacidades.setCapacidadazucar(capacidades.getCapacidadazucar()- vaso6.getAzucar());
                         
                         pagado = 0;
                         pagar = vaso6.getPrecio();
                         System.out.println("La cantidad a pagar es de: $" + vaso6.getPrecio());
                         do
                         {
                             System.out.println("Ingrese la moneda $10, $5, $2 y $1 ");
                             pagado = Float.parseFloat(entrada.readLine()) + pagado;
                         } while (pagado < pagar); 

                         if(pagado==pagar)
                         { 
                             System.out.println("\n!Gracias por su compra!\n");
                         }       
                         else
                         {
                             System.out.println("Su cambio es de: " + (pagado - pagar));
                         }


                         vasosvendidos.add(vaso6);     
                         System.out.println("La capacidad de cafe actual es de " + capacidades.getCapacidadcafe() + " gramos");
                         System.out.println("La capacidad de azucar actual es de " + capacidades.getCapacidadazucar()+ " gramos");
                         System.out.println("La capacidad de agua actual es de " + capacidades.getCapacidadagua()+ " litros");
                         
                     }     
                     else
                     {
                         System.out.println("Lo siento , no hay insumos.");
                         System.out.println("¿Desea agregar insumos? \n\n 1. Si. \n 2. No.");
                         opcioninsumos = Integer.parseInt(entrada.readLine());
                         
                         if(opcioninsumos == 1)
                         {
                             System.out.println("¿Cuantos gramos de cafe desea agregar?");
                             cafeextra = Integer.parseInt(entrada.readLine());
                             
                             if ((capacidades.getCapacidadcafe() + cafeextra) <= 2000)
                             {
                                 capacidades.setCapacidadcafe(capacidades.getCapacidadcafe() + cafeextra);
                                 System.out.println("La capacidad actual de cafe es de: " + capacidades.getCapacidadcafe());
                                 
                             }
                             else
                             {
                                 System.out.println("Lo siento, no es posible agregar mas gramos por que rebasa la capacidad de 2000");
                             }
                         }
 
                         
                     }

                 }
             }
        }
        
        System.out.println("\n----- Reporte de la informacion -----");
        System.out.println("El total de vasos vendidos son: " + vasosvendidos.size());
        System.out.println("El desglose detallado de los vasos vendidos es: ");
        
        for ( int i=0; i< vasosvendidos.size();i++) 
            {
             Vasos temporal = new Vasos();
             temporal = vasosvendidos.get(i);
             importetotal=temporal.getPrecio() + importetotal;
             System.out.println("\t" + temporal.getNombre());
            }
        System.out.println("El importe total de venta es de: $" + importetotal);
    }
}
    
