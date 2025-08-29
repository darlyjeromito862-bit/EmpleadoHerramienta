/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Logica_Negocio;

/**
 *
 * @author Asus
 */
public class Herramienta {
   // Atributos
    public String NomHerramienta;
    private String Id;
    //constructores
    public Herramienta(){
        
    }

    public Herramienta(String NomHerramienta, String Id) {
        this.NomHerramienta = NomHerramienta;
        this.Id = Id;
    }

    public String getNomHerramienta() {
        return NomHerramienta;
    }

    public void setNomHerramienta(String NomHerramienta) {
        this.NomHerramienta = NomHerramienta;
    }

    public String getId() {
        return Id;
    }

    public void setId(String Id) {
        this.Id = Id;
    }
    
}
