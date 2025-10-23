package SRC.Model;

import java.util.ArrayList;
import java.util.InputMismatchException;

public class Proveedor extends Usuario {
    
    ArrayList<Productos>listaProductosEntregar;
    public Proveedor(String nombre, String email, String contraseña)throws InputMismatchException, NullPointerException {
        super(nombre, email, contraseña);
        this.listaProductosEntregar= new ArrayList<>();
    }
    public ArrayList<Productos> getListaProductosEntregar() {
        return listaProductosEntregar;
    }
    public void setListaProductosEntregar(ArrayList<Productos> listaProductosEntregar) {
        this.listaProductosEntregar = listaProductosEntregar;
    }
    
    
}
