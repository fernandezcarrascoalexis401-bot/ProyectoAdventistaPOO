/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;

/**
 *
 * @author User
 */
public class Miembro extends people {

    String dni;

    public Miembro() {
    }

   

    public Miembro(String dni, String Nombre, String MiembroTipo, int ID) {
        super(Nombre, MiembroTipo, ID);
        this.dni = dni;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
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
