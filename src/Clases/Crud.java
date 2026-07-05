/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;

/**
 *
 * @author User
 */
public class Crud {

    private Donation[] d;
    private int ContarMiembro;

    public Crud(int ContarMiembro) {
        d = new Donation[ContarMiembro];
        ContarMiembro = 0;
    }

    public void addPeople(Donation pe) {
        if (ContarMiembro < d.length) {
            d[ContarMiembro++] = pe;
            System.out.println("succefull");

        } else {
            System.out.println("not succefull");
        }

    }

    public void UpdatePeople(String tipo, int ID) {
        for (int i = 0; i < ContarMiembro; i++) {
            if (d[i].getPeo().getID() == ID) {
                d[i].setMonto(tipo);
                System.out.println("succefull");

            }

        }
        System.out.println("Nor succefull");
    }

    public void DeletePeople(int id) {
        for (int i = 0; i < ContarMiembro; i++) {
            if (d[i].getPeo().getID() == id) {
                for (int j = i; j < ContarMiembro - 1; j++) {
                    d[j] = d[j + 1];

                }
                d[--ContarMiembro] = null;
                System.out.println("delete succefull");

            }

        }
        System.out.println("not succefull");
    }

    public void viewPeople() {

        for (int i = 0; i < ContarMiembro; i++) {
            d[i].viewInformation();

        }

    }

}
