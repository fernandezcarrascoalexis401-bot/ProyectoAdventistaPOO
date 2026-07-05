/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ControllerImpl;

import Clases.TiposDonacion;
import ControllerDao.TipoDonacionDao;
import Util.ConexionSingleton;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

/**
 *
 * @author User
 */
public class TipoMiembroDaoImpl implements TipoDonacionDao {

    private Connection cn;

    @Override
    public TiposDonacion SearchByid(int id) {
        TiposDonacion t = new TiposDonacion();
        boolean flag = false;
        PreparedStatement st;
        String query = null;
        ResultSet rs;
        try {
            query = "SELECT * FROM tipo WHERE IdTipo=? ";
            cn = ConexionSingleton.getConnection();
            st = cn.prepareStatement(query);
            st.setInt(1, id);
            rs = st.executeQuery();
            if (rs.next()) {
                t = new TiposDonacion();
                t.setIdTipo(rs.getInt("IdTipo"));
                t.setTipo(rs.getString("Tipo"));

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
        return t;
    }

}
