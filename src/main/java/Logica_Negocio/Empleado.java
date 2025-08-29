/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Logica_Negocio;

/**
 *
 * @author Asus
 */
public class Empleado {
    // Atributos 
    public String Nombre,Apellido;
    private String Identificacion;
    // creaer objeto para la asociacion
    public Herramienta objHerramienta;
    
    //constructores
    public Empleado(){
        
    }

    public Empleado(String Nombre, String Apellido, String Identificacion, Herramienta objHerramienta) {
        this.Nombre = Nombre;
        this.Apellido = Apellido;
        this.Identificacion = Identificacion;
        this.objHerramienta = objHerramienta;
    }

    public String getNombre() {
        return Nombre;
    }

    public void setNombre(String Nombre) {
        this.Nombre = Nombre;
    }

    public String getApellido() {
        return Apellido;
    }

    public void setApellido(String Apellido) {
        this.Apellido = Apellido;
    }

    public String getIdentificacion() {
        return Identificacion;
    }

    public void setIdentificacion(String Identificacion) {
        this.Identificacion = Identificacion;
    }

    public Herramienta getObjHerramienta() {
        return objHerramienta;
    }

    public void setObjHerramienta(Herramienta objHerramienta) {
        this.objHerramienta = objHerramienta;
    }
    
}
