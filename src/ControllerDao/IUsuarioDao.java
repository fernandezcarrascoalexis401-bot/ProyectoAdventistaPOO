/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package ControllerDao;

import Clases.User;

/**
 *
 * @author User
 */
public interface IUsuarioDao {
    public User loging(String user, String password);
    public User SearshByDNI(String dni);
    public boolean update(User user);
    
    
}
