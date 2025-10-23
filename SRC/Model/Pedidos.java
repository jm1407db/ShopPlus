package SRC.Model;

import java.util.ArrayList;

import javax.management.openmbean.OpenDataException;
import javax.swing.JOptionPane;

import SRC.Model.Excepciones.OperacionInvalida;

public class Pedidos {
    private String nombreCliente;
    private String idPedido;
    private ArrayList <Productos>listaProductosPedidos;
    public Pedidos(String nombreCliente, String idPedido) {
        this.nombreCliente = nombreCliente;
        this.idPedido = idPedido;
        this.listaProductosPedidos= new ArrayList<>();
    }
    public void añadirProducto(Productos productoElegido)throws NullPointerException,OperacionInvalida, OpenDataException{
        if (productoElegido==null) {
            throw new NullPointerException("El productos no puede ser nulo");
        }
        if (productoElegido.getUnidades()<=0) {
            throw new OperacionInvalida("No se puede realizar el proceso de compra por que no hay unidades disponibles");
        }
        listaProductosPedidos.add(productoElegido);
        productoElegido.setUnidades((productoElegido.getUnidades())-1);
        JOptionPane.showMessageDialog(null, "Producto seleccionado correctamente");
    }
    public String infoProductosPedido(){
        String info="";
        for (Productos productos : listaProductosPedidos) {
            info+=" Nombre"+productos.getNombre()+" Id:"+productos.getId()+" Precio"+productos.getPrecio()+"||";
        }
        return info;
    }
    public String getNombreCliente() {
        return nombreCliente;
    }
    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }
    public String getIdPedido() {
        return idPedido;
    }
    public void setIdPedido(String idPedido) {
        this.idPedido = idPedido;
    }

    
}

