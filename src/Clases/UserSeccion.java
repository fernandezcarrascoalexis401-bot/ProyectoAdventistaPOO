/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;

/**
 *
 * @author User
 */
public class UserSeccion {
    private static UserSeccion instance;
    public User user;

    public UserSeccion() {
    }
    public static UserSeccion getInstance(){
        if (instance==null ) {
            instance = new UserSeccion();
            
        }
        return instance;
    
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
    
    
}
