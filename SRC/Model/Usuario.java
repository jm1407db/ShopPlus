package SRC.Model;

import java.util.InputMismatchException;

public abstract class Usuario {
    private String nombre;
    private String email;
    private String contraseña;
    
    public Usuario(String nombre, String email, String contraseña) throws InputMismatchException,NullPointerException{
        if (nombre==null || nombre.trim().isEmpty()||email==null||email.trim().isEmpty()||contraseña==null||email.trim().isEmpty()) {
            throw new NullPointerException("El valor de los atributos para el objeto usuario no puede ser vacio o nulo"); 
        }
        this.nombre = nombre;
        this.email = email;
        this.contraseña = contraseña;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public String getContraseña() {
        return contraseña;
    }
    public void setContraseña(String contraseña) {
        this.contraseña = contraseña;
    }
    
    
}