/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Test;

import ControllerDao.MiembroDao;
import ControllerImpl.MiembrosImpl;
import Util.ConexionSingleton;
import java.sql.Connection;
import Clases.Miembro;
import ControllerDao.DonacionDao;
import ControllerImpl.DonacionImpl;
import java.util.List;
import Clases.Donation;

/**
 * import Util.ConexionSingleton; import java.sql.Connection;
 *
 * /**
 *
 * @author User
 */
public class Test {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Test t = new Test();
        t.tesConection();
        //t.ListaMiembro();
        //t.InserMiembro();
        //t.updateMiembro();
        //t.DeleteMiembro();
        //t.BuscarSeachId();
        //t.ListaDonacion();
        //t.delete();
    }

    void tesConection() {
        ConexionSingleton c = new ConexionSingleton();
        try {

            Connection connection = c.getConnection();
            if (connection != null && !connection.isClosed()) {
                System.out.println("Conexion satisfatoria");
            } else {
                System.out.println("No se puede establecer conexion");
            }
        } catch (Exception e) {
            System.out.println("Error de conexion" + e.getMessage());
            e.printStackTrace();
        }

    }

    public void ListaMiembro() {
        MiembroDao mDao = new MiembrosImpl();
        List<Miembro> listMiembros = mDao.listMiembro();
        if (listMiembros != null && !listMiembros.isEmpty()) {
            for (Miembro listMiembro : listMiembros) {
                System.out.println("Id: " + listMiembro.getID());
                System.out.println("Nombre: " + listMiembro.getNombre());
                System.out.println("Dni: " + listMiembro.getDni());
                System.out.println("Tipo de miembro es: " + listMiembro.getMiembroTipo());

            }

        }

    }

    public void InserMiembro() {
        MiembroDao mDao = new MiembrosImpl();
        Miembro m = new Miembro();
        m.setNombre("Marina");
        m.setDni("33668890");
        m.setMiembroTipo("Activo");
        boolean resultado = mDao.insert(m);
        if (resultado) {
            System.out.println("Success!!");
            ListaMiembro();

        } else {

            System.out.println("no se pudo insertar un producto algo esta mal");
        }

    }

    private void updateMiembro() {
        Miembro m = new Miembro();
        m.setID(4);
        m.setNombre("Marina");
        m.setDni("33668890");
        m.setMiembroTipo("Anonimo");
        MiembroDao mDao = new MiembrosImpl();
        boolean resultado = mDao.update(m);
        if (resultado) {
            System.out.println("sucess!! actulizar ");

        } else {
            System.out.println("Error");
        }

    }

    public void DeleteMiembro() {
        MiembroDao mDao = new MiembrosImpl();
        Miembro m = new Miembro();
        boolean resultado = mDao.delete(4);
        if (resultado) {
            System.out.println("Sucess!!!! se elimino con exito");

        } else {
            System.out.println("errorrrr");

        }

    }

    public void BuscarSeachId() {
        Miembro m = new Miembro();
        MiembroDao mDao = new MiembrosImpl();
        Miembro resultado = mDao.SearchByid(3);
        System.out.println("Id: " + resultado.getID() + " " + "Nombre: " + resultado.getNombre() + " " + "Dni: " + " " + resultado.getDni() + " " + "Tipo de miembro es: " + " " + resultado.getMiembroTipo());

    }

    public void ListaDonacion() {
        DonacionDao dDao = new DonacionImpl();
        List<Donation> listdona = dDao.ListDonacion();
        if (listdona != null || listdona.isEmpty()) {
            for (Donation donation : listdona) {
                System.out.println("Id: " + " " + donation.getId());
                System.out.println("Nombre: " + " " + donation.getMiembro().getNombre());
                System.out.println("Con el monto de: " + " " + donation.getMonto());
                System.out.println("Tipo: " + " " + donation.getTipo().getTipo());
                System.out.println("Descripcion: " + " " + donation.getDescripcion());

            }

        }

    }

    public void delete() {
        Donation dona = new Donation();
        DonacionDao Dao = new DonacionImpl();
        boolean result = Dao.delete(9);
        if (result) {
            System.out.println("Sucess!!!! se elimino con exito");
        } else {
            System.out.println("errorrrr");
        }

    }
}
