/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Logica_Cliente;

import java.util.Scanner;
import Logica_Negocio.Empleado;
import Logica_Negocio.Herramienta;


public class Main {

    /**
     Una empresa de aseo tiene como requisito guardar los datos de sus empleados se debe guardar el nombre, 
apellido, identificación. se dice que un empleado tiene asignada una herramienta .
la herramienta hay que guardar su nombre y su id.
     * @param args
     */
    public static void main(String[] args) {
       String nombre,apellido,identificacion ; 
       String nomherramienta,id;
       Scanner scan=new Scanner (System.in);
       
       System.out.println("Digitar el nombre de la herramienta");
        nomherramienta=scan.nextLine();
        
       System.out.println("digitar el id de la herramienta");
          id=scan.nextLine();
           //crear objeto de tipo herramienta
           Herramienta objHerramienta=new Herramienta(nomherramienta,id);
           
          
        System.out.println("Digitar el nombre del empleado:");
        nombre= scan.nextLine();
        System.out.println("Digitar el apellido de la persona");
        apellido= scan.nextLine();
        System.out.println("Digtar la identificacion de la persona");
        identificacion=scan.nextLine();
         // crear objeto de tipo emple 
         Empleado objEmpleado=new Empleado(nombre,apellido,identificacion,objHerramienta);
          System.out.println("El nombre del empleado es:"+"\t"+objEmpleado.getNombre());
        System.out.println("El apellido de la persona es:"+"\t"+objEmpleado.getApellido());
         System.out.println("El id de la persona es:"+"\t"+objEmpleado.getIdentificacion());
        System.out.println("la herramienta del empleado es:"+"\t"+objEmpleado.getObjHerramienta().getNomHerramienta());
        System.out.println("el id de la herramienta del Empleado es de : "+"\t"+objEmpleado.getObjHerramienta().getId());
    }
    }