/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;

/**
 *
 * @author User
 */
public class Donation {

    private TiposDonacion Tipo;
    private String Monto;
    private Miembro miembro;
    private people peo;
    private int id;
    private String descripcion;

    public Donation() {
    }

    public Donation(TiposDonacion Tipo, String Monto, Miembro miembro, people peo, int id, String descripcion) {
        this.Tipo = Tipo;
        this.Monto = Monto;
        this.miembro = miembro;
        this.peo = peo;
        this.id = id;
        this.descripcion = descripcion;
    }

    public TiposDonacion getTipo() {
        return Tipo;
    }

    public void setTipo(TiposDonacion Tipo) {
        this.Tipo = Tipo;
    }

    public String getMonto() {
        return Monto;
    }

    public void setMonto(String Monto) {
        this.Monto = Monto;
    }

    public Miembro getMiembro() {
        return miembro;
    }

    public void setMiembro(Miembro miembro) {
        this.miembro = miembro;
    }

    public people getPeo() {
        return peo;
    }

    public void setPeo(people peo) {
        this.peo = peo;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }



    public void viewInformation() {
        System.out.println("Id: " + peo.getID() + "--Nombre: " + peo.getNombre() + "--Tipo de donacion" + "  " + Tipo.getTipo() + "--Moonto: " + Monto + "--Descripcion: " + Tipo.getDescripcion());

    }

}
