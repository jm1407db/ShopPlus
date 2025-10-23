package SRC.Model;

import java.util.ArrayList;
import java.util.InputMismatchException;

import SRC.Model.Excepciones.OperacionInvalida;
import SRC.Model.Excepciones.UsuarioInvalido;

public class Administrador extends Usuario {
    private ArrayList<Productos>listaProductostotales;
    private ArrayList<Cliente>ListaClientes;
    private ArrayList<Proveedor>listaProveedores;
    public Administrador(String nombre, String email, String contraseña) throws InputMismatchException, NullPointerException {
        super(nombre, email, contraseña);
    }
    public Proveedor buscarProveedor(String contraseña){
        for (Proveedor proveedor : listaProveedores) {
            if (contraseña.equals(proveedor.getContraseña())) {
                return proveedor;
            }
        }
        return null;
    }
    public Productos buscarProducto(String idProducto){
        Productos productos= null;
        for (Productos producto : listaProductostotales) {
            if (idProducto.equals(producto.getId())) {
                productos=producto;
                return productos;
            }
        }
        return null;
    }
    public String infoProductos(){
        String info="";
        for (Productos productos : listaProductostotales) {
            info+=" Nombre"+productos.getNombre()+" Id:"+productos.getId()+" Precio"+productos.getPrecio()+"||";
        }
        return info;
    }
    public void añadirProducto(Productos producto)throws NullPointerException{
        if (producto==null) {
            throw new NullPointerException("El producto no puede ser nulo");
        }
        listaProductostotales.add(producto);
    }
    public void añadirCliente(Cliente cliente)throws NullPointerException{
        if (cliente==null) {
            throw new NullPointerException("El cliente no puede ser nulo");
        }
        ListaClientes.add(cliente);
    }
    public void añadirProductosAlPorMayor(ArrayList<Productos> listaProductosRecibidos) throws OperacionInvalida{
        for (Productos productos : listaProductosRecibidos) {
            if (buscarProducto(productos.getId())!=null) {
                buscarProducto(productos.getId()).setUnidades(buscarProducto(getContraseña()).getUnidades()+productos.getUnidades());
            }
        }
    }
    public Cliente buscarCliente(String contraseña){
        for (Cliente cliente : ListaClientes) {
            if (cliente.getContraseña().equals(contraseña)) {
                return cliente;
            }
        }
        return null;
    }
    public ArrayList<Productos> getListaProductostotales() {
        return listaProductostotales;
    }
    public void setListaProductostotales(ArrayList<Productos> listaProductostotales) {
        this.listaProductostotales = listaProductostotales;
    }
    public ArrayList<Cliente> getListaClientes() {
        return ListaClientes;
    }
    public void setListaClientes(ArrayList<Cliente> listaClientes) {
        ListaClientes = listaClientes;
    }
    public ArrayList<Proveedor> getListaProveedores() {
        return listaProveedores;
    }
    public void setListaProveedores(ArrayList<Proveedor> listaProveedores) {
        this.listaProveedores = listaProveedores;
    }
    

    
}
