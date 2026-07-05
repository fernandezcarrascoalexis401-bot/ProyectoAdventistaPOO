/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ControllerImpl;

import Clases.Donation;
import ControllerDao.DonacionDao;
import java.util.List;
import java.sql.*;
import Clases.Miembro;
import Clases.TiposDonacion;
import Util.ConexionSingleton;
import java.util.ArrayList;

/**
 *
 * @author User
 */
public class DonacionImpl implements DonacionDao {

    private Connection cn;

    @Override
    public List<Donation> ListDonacion() {
        List<Donation> lista = null;
        Donation d;
        PreparedStatement st;
        ResultSet rs;
        String query;
        Miembro m;
        TiposDonacion t;
        try {
            query = "SELECT d.idDonacion, m.Nombres, m.Dni, t.Tipo, d.Monto, d.Descripcion, m.Miembro_Tipo \n"
                    + "FROM donacion d, miembros m, tipo t \n"
                    + "WHERE d.idmiembro = m.idMiembros AND d.Idtipo = t.IdTipo;";
            lista = new ArrayList<>();
            cn = ConexionSingleton.getConnection();
            st = cn.prepareStatement(query);
            rs = st.executeQuery();
            while (rs.next()) {
                d = new Donation();
                m = new Miembro();
                t = new TiposDonacion();
                d.setId(rs.getInt("idDonacion"));
                m.setNombre(rs.getString("Nombres"));
                m.setDni(rs.getString("Dni"));
                t.setTipo(rs.getString("Tipo"));
                d.setMonto(rs.getString("Monto"));
                d.setDescripcion(rs.getString("Descripcion"));
                m.setMiembroTipo(rs.getString("Miembro_Tipo"));
                d.setMiembro(m);
                d.setTipo(t);
                lista.add(d);
            }

        } catch (Exception e) {
            System.out.println("error al listar un miembro" + e.getMessage());
            try {
                cn.rollback();
            } catch (Exception ex) {
            }
        } finally {
            if (cn != null) {
                try {

                } catch (Exception e) {
                }

            }
        }
        return lista;

    }

    @Override
    public boolean insert(Donation donacion) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public boolean update(Donation donacion) {
        boolean flag = false;
        Donation dona;
        PreparedStatement st;
        ResultSet rs;
        String query;
        try {
            query = "UPDATE donacion SET Idtipo=?, Monto=?, Descripcion=?, idmiembro=? WHERE idDonacion=?";
            cn = ConexionSingleton.getConnection();
            st = cn.prepareStatement(query);
            st.setInt(1, donacion.getId());
            st.setInt(2, donacion.getTipo().getIdTipo());
            st.setString(3, donacion.getMonto());
            st.setString(4, donacion.getDescripcion());
            st.setInt(5, donacion.getMiembro().getID());

        } catch (Exception e) {
            System.out.println("Error al insertar" + e.getMessage());
            try {
                cn.rollback();
            } catch (Exception ex) {
                flag = false;
            }
        } finally {

            if (cn != null) {
                try {

                } catch (Exception e) {
                }

            }
        }
        return flag;

    }

    @Override
    public boolean delete(int id) {
        boolean flag = false;
        PreparedStatement st;
        String query = null;
        try {
            query = "DELETE FROM donacion WHERE idDonacion=?";
            cn = ConexionSingleton.getConnection();
            st = cn.prepareStatement(query);
            st.setInt(1, id);
            st.executeUpdate();
            flag = true;
        } catch (Exception e) {
            System.out.println("Error al eliminar: " + e.getMessage());
            try {
                cn.rollback();

            } catch (Exception ex) {
            }
            System.out.println("Error. no se pudo Eliminar");
        } finally {
            if (cn != null) {
                try {

                } catch (Exception ex) {
                }
            }
        }
        return flag;
    }

    @Override
    public Donation SearchByid(int id) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

}
