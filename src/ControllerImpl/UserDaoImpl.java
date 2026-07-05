/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ControllerImpl;

import Clases.User;
import ControllerDao.IUsuarioDao;
import Util.ConexionSingleton;
import java.sql.*;
import Util.ConexionSingleton;
import java.sql.PreparedStatement;
import java.util.ArrayList;
import java.util.List;

public class UserDaoImpl implements IUsuarioDao {

    private Connection cn;

    @Override
    public User loging(String user, String password) {
        User us = null;
        List<User> lista = new ArrayList<>();
        PreparedStatement st;
        ResultSet rs;
        String query;
        try {
            query = "SELECT * FROM login WHERE User=? and Password=?";
            cn = ConexionSingleton.getConnection();
            st = cn.prepareStatement(query);
            st.setString(1, user);
            st.setString(2, password);
            rs = st.executeQuery();
            while (rs.next()) {
                User u = new User();
                u.setId(rs.getInt("id"));
                u.setUser(rs.getString("User"));
                u.setPassword(rs.getString("Password"));
                u.setDni(rs.getString("Dni"));
                lista.add(u);
                us = u;
            }
        } catch (Exception e) {
            System.out.println("Error al listar un miembro: " + e.getMessage());
            try {
                cn.rollback();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }
        return us;
    }

    @Override
    public User SearshByDNI(String dni) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public boolean update(User user) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

}
