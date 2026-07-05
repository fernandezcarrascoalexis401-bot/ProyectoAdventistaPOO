/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;

/**
 *
 * @author User
 */
abstract class people {

    String Nombre;
    String MiembroTipo;
    int ID;

    public people() {
    }
    
    
    

    public people(String Nombre, String MiembroTipo, int ID) {
        this.Nombre = Nombre;
        this.MiembroTipo = MiembroTipo;
        this.ID = ID;
    }

    public String getNombre() {
        return Nombre;
    }

    public void setNombre(String Nombre) {
        this.Nombre = Nombre;
    }

    public String getMiembroTipo() {
        return MiembroTipo;
    }

    public void setMiembroTipo(String MiembroTipo) {
        this.MiembroTipo = MiembroTipo;
    }

    public int getID() {
        return ID;
    }

    public void setID(int ID) {
        this.ID = ID;
    }

 

    

}
