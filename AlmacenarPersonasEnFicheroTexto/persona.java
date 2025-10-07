/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio2.AlmacenarPersonasEnFicheroTexto;

/**
 *
 * @author sergiogutierrez
 */
public class persona {
    
       //Atributos
    private String nombre;
    private String apellido;
    private String ciudad;
    private String nacionalidad;
    private int edad;        
    
 
    //Constructor con todos los atributos
    public persona (String nombre, String apellido, String ciudad, String nacionalidad, int edad){
        
        this.nombre = nombre;
        this.apellido = apellido;
        this.ciudad = ciudad;
        this.nacionalidad = nacionalidad;
        this.edad = edad;
    }
    
    
    //Getters y Setters
    
    public String getNombre(){
        return nombre;
    }
    
    public void setNombre (String nombre){
        this.nombre = nombre;
    }
    
    public String getApellido(){
        return apellido;
    }
    
    public void setApellido(String apellido) {
        this.apellido = apellido;
    }
    
    public String getCiudad(){
        return ciudad;
    }
    
    
    public void setCiudad(String ciudad){
        this.ciudad = ciudad;
        
    }
    
    public String getNacionalidad(){
        return nacionalidad;
    }
    
    public void setNacionalidad(String nacionalidad){
        this.nacionalidad = nacionalidad;
    }
    
    public int getEdad(){
        
        return edad;
    }
    
    public void setEdad(int edad){
        this.edad = edad;
        
    }
    
    //Metodo para mostrar todos los campos
    
   public String toString(){
     return nombre + "," + apellido + "," + ciudad + "," + nacionalidad + "," + edad;

   }
          
    
}


