/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;

/**
 *
 * @author User
 */
public class TiposDonacion {

    private int idTipo;
    private String tipo;
   
    private String Descripcion;

    public TiposDonacion() {
    }

    public TiposDonacion(int idTipo, String tipo, String Descripcion) {
        this.idTipo = idTipo;
        this.tipo = tipo;
        this.Descripcion = Descripcion;
    }

    public int getIdTipo() {
        return idTipo;
    }

    public void setIdTipo(int idTipo) {
        this.idTipo = idTipo;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getDescripcion() {
        return Descripcion;
    }

    public void setDescripcion(String Descripcion) {
        this.Descripcion = Descripcion;
    }
    
    

   

    
    

    
    public void Tip(){
        if (tipo.equalsIgnoreCase("Vieveres")) {
            System.out.println("--Viveress: " + tipo + "--Descripcion: " + Descripcion  );
            
        } 
    
    }
    

}
