/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Clases;

/**
 *
 * @author User
 */
public class NewMain {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Crud c = new Crud(4);
      Miembro m = new Miembro("123456", "Jeyner", "Activo", 1);
      Miembro m2 = new Miembro("7899", "Jahir", "Activo", 2);
     /// TiposDonacion t = new TiposDonacion("Viveres", "Kilos de arroz");
     // TiposDonacion t1 = new TiposDonacion("Diezmo", "Es un diezmo");
        //Donation d = new Donation(t, 2, m, m);
       // Donation d1 = new Donation(t1, 10.30, m2, m2);
       ///Donation d = new Donation(t, "20.30", m, m, 1, "");
       //c.addPeople(d);
        
        //c.addPeople(d);
        //c.addPeople(d1);
        
        c.viewPeople();
        

    }

}
