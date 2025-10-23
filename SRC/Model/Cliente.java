package SRC.Model;

import java.util.ArrayList;
import java.util.InputMismatchException;

public class Cliente extends Usuario{
    private ArrayList<Pedidos> listaPedidos;
    public Cliente(String nombre, String email, String contraseña) throws InputMismatchException, NullPointerException {
        super(nombre, email, contraseña);
        this.listaPedidos=new ArrayList<>();
    }
    public void realizarPedido(Pedidos pedidoRealizado)throws NullPointerException{
        if (pedidoRealizado==null) {
            throw new NullPointerException("El pedido realizado no puede ser nulo");
        }
        listaPedidos.add(pedidoRealizado);
    }
    public String consultarPedidos(){
        String informacion="";
        for (Pedidos pedidos : listaPedidos) {
            informacion+="id pedido:"+pedidos.getIdPedido()+" Usuario:"+pedidos.getNombreCliente()+" Informacion Productos:-->"+pedidos.infoProductosPedido()+"\n";
        }
        return informacion;
    }
    
    
}
