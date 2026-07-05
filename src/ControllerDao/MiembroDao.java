/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package ControllerDao;

/**
 *
 * @author User
 */
import Clases.Miembro;
import java.util.List;

public interface MiembroDao {

    public List<Miembro> listMiembro();

    public boolean insert(Miembro mi);

    public boolean update(Miembro mi);

    public boolean delete(int id);

    public Miembro SearchByid(int id);
}


