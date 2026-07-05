/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ControllerImpl;

import Clases.Miembro;
import ControllerDao.MiembroDao;
import Util.ConexionSingleton;
import java.util.List;
import java.sql.*;
import java.util.ArrayList;

/**
 *
 * @author User
 */
public class MiembrosImpl implements MiembroDao {

    private Connection cn;

    @Override
    public List<Miembro> listMiembro() {
        List<Miembro> lista = null;
        Miembro m;
        PreparedStatement st;
        ResultSet rs;
        String query;
        try {
            query = "SELECT * FROM miembros;";
            lista = new ArrayList<>();
            cn = ConexionSingleton.getConnection();
            st = cn.prepareStatement(query);
            rs = st.executeQuery();
            while (rs.next()) {
                m = new Miembro();
                m.setID(rs.getInt("idMiembros"));
                m.setNombre(rs.getString("Nombres"));
                m.setDni(rs.getString("Dni"));
                m.setMiembroTipo(rs.getString("Miembro_Tipo"));
                lista.add(m);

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
    public boolean insert(Miembro mi) {
        boolean flag = false;
        List<Miembro> lista = null;
        Miembro m;
        PreparedStatement st;
        ResultSet rs;
        String query;
        try {
            query = "INSERT INTO miembros (Nombres,Dni, Miembro_Tipo)"
                    + "VALUES (?, ?, ?)";
            cn = ConexionSingleton.getConnection();
            st = cn.prepareStatement(query);
            st.setString(1, mi.getNombre());
            st.setString(2, mi.getDni());
            st.setString(3, mi.getMiembroTipo());
            st.executeUpdate();
            flag = true;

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
    public boolean update(Miembro mi) {
        boolean flag = false;
        List<Miembro> lista = null;
        Miembro m;
        PreparedStatement st;
        ResultSet rs;
        String query;
        try {
            query = "UPDATE miembros SET Nombres=?, Dni=?, Miembro_Tipo=? WHERE idMiembros=? ";
            cn = ConexionSingleton.getConnection();
            st = cn.prepareStatement(query);
            st.setString(1, mi.getNombre());
            st.setString(2, mi.getDni());
            st.setString(3, mi.getMiembroTipo());
            st.setInt(4, mi.getID());
            st.executeUpdate();
            flag = true;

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
            query = "DELETE FROM miembros persona WHERE idMiembros=?";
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
        } finally {
            if (cn != null) {
                try {

                } catch (Exception ex) {
                }
            }
            return flag;
        }

    }

    @Override
    public Miembro SearchByid(int id) {
        Miembro m = new Miembro();
        boolean flag = false;
        PreparedStatement st;
        String query = null;
        ResultSet rs;
        try {
            query = "SELECT * FROM miembros WHERE idMiembros=? ";
            cn = ConexionSingleton.getConnection();
            st = cn.prepareStatement(query);
            st.setInt(1, id);
            rs = st.executeQuery();
            if (rs.next()) {
                m = new Miembro();
                m.setID(rs.getInt("idMiembros"));
                m.setNombre(rs.getString("Nombres"));
                m.setDni(rs.getString("Dni"));
                m.setMiembroTipo(rs.getString("Miembro_Tipo"));
                
            }
        } catch (Exception e) {
             System.out.println("Error al buscar");
            try {
                cn.rollback();
            } catch (Exception ex) {
            }
        } finally {
             if (cn != null) {
                try {

                } catch (Exception ed) {
                }

            }
        }
        return m;

    }

}
