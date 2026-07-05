/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package ControllerDao;

/**
 *
 * @author User
 */
import Clases.Donation;
import java.util.List;


public interface DonacionDao {
     public List<Donation> ListDonacion();

    public boolean insert(Donation donacion);

    public boolean update(Donation donacion);

    public boolean delete(int id);

    public Donation SearchByid(int id);
    
}
