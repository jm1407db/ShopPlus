package SRC.Controller;

import java.io.IOException;
import java.util.ArrayList;
import java.util.InputMismatchException;

import javax.management.openmbean.OpenDataException;
import javax.swing.JOptionPane;

import SRC.Model.Administrador;
import SRC.Model.Cliente;
import SRC.Model.Pedidos;
import SRC.Model.Productos;
import SRC.Model.Proveedor;
import SRC.Model.Excepciones.OperacionInvalida;
import SRC.Model.Excepciones.ProductoNoEncontrado;
import SRC.Model.Excepciones.UsuarioInvalido;

public class Main {
    public static void main(String[] args) throws UsuarioInvalido, NullPointerException, OpenDataException, OperacionInvalida,ProductoNoEncontrado, IOException{
        WriteClientes writeClientes= new WriteClientes();
        WriteProductos writeProductos= new WriteProductos();
        WriteProveedores writeProveedores= new WriteProveedores();
        LoadClientes loadClientes= new LoadClientes();
        LoadProductos loadProductos= new LoadProductos();
        LoadProveedores loadProveedores= new LoadProveedores();
        Administrador admin= new Administrador("Julian", "jm8679@gmail.com", "123");
        ArrayList<Productos>productos=loadProductos.LoaderProductos("Productos.txt");
        admin.setListaProductostotales(productos);
        ArrayList<Cliente>clientes=loadClientes.LoaderClientes("Clientes.txt");
        admin.setListaClientes(clientes);
        ArrayList<Proveedor>proveedores=loadProveedores.LaoderProveedores("Proveedores.txt");
        admin.setListaProveedores(proveedores);
        byte user=12;
        try{ 
            do {
                JOptionPane.showMessageDialog(null, "Bienvendio a ShopPlus ");
                user=Byte.parseByte(JOptionPane.showInputDialog(null, "Si desea (PRESIONE) 1 ingresar como cliente, 2 ingresar como proveedor, 3 SALIR"));
                switch (user) {
                    case 1:
                        do {
                        user=Byte.parseByte(JOptionPane.showInputDialog("Presiona 1 Para iniciar sesion, 2 registrarse, 0 salir"));
                        switch (user) {
                            case 1:
                                String contraseña=JOptionPane.showInputDialog("Por favor digite su contraseña");
                                if (contraseña.equals(admin.buscarCliente(contraseña).getContraseña())) {
                                    do{ 
                                        user=Byte.parseByte(JOptionPane.showInputDialog("PRESIONE 1 PARA REALIZAR UN PEDIDO, 2 PARA VER SUS PEDIDO, 3 SALIR"));
                                        switch (user) {
                                            case 1:
                                                Pedidos pedido = new Pedidos(admin.buscarCliente(contraseña).getNombre(), contraseña);
                                                String id="";
                                                do{ try{ 
                                                    System.out.println("Los productos que tenemos en venta son "+admin.infoProductos());
                                                    id=JOptionPane.showInputDialog("Escriba el id del producto correspondiente para agregarlo al pedido,Si desea finalizar el pedido presion 0");
                                                    if (admin.buscarProducto(id)!=null) {
                                                        Productos producto= admin.buscarProducto(id);
                                                        pedido.añadirProducto(producto);
                                                    }else if(!id.equals("0")){
                                                        JOptionPane.showMessageDialog(null, "El producto no se encontro");
                                                    }
                                                    }catch(NumberFormatException t){
                                                        JOptionPane.showMessageDialog(null, "El dato numerico no puede ser nada o letra "+t);
                                                    }catch(InputMismatchException k){
                                                        JOptionPane.showMessageDialog(null,"La entrada no corresponde al tipo de datos "+ k);
                                                    }catch(NullPointerException j){
                                                        JOptionPane.showMessageDialog(null, "El valor no puede ser nulo s"+j);
                                                    }
                                                }while (!id.equals("0"));
                                                    admin.buscarCliente(contraseña).realizarPedido(pedido);
                                                    writeProductos.SaveFiles("Productos.txt", admin.getListaProductostotales());
                                                break;
                                        
                                            case 2:
                                                System.out.println(admin.buscarCliente(contraseña).consultarPedidos());
                                                break;
                                        }
                                    }while (user!=3);
                                }else{
                                    JOptionPane.showMessageDialog(null, "El Cliente no se encontro");
                                }
                                break;
                            case 2:
                                String nombre=JOptionPane.showInputDialog("Escriba su nombre");
                                String email=JOptionPane.showInputDialog("Escriba su email");
                                String contraseñaUser=JOptionPane.showInputDialog("Escriba su contraseña");
                                admin.añadirCliente(new Cliente(nombre, email, contraseñaUser));
                                WriteClientes.SaveFiles("Clientes.txt", admin.getListaClientes());
                                break;
                        }
                        } while (user!=0);
                        break;
                
                    case 2:
                        do {
                            user=Byte.parseByte(JOptionPane.showInputDialog(null,"PRESIONE 1 Para iniciar sesion, 2 para registrarse, 0 para salir"));
                            switch (user) {
                                case 1:
                                String contraseña=JOptionPane.showInputDialog(null, "Escriba su contraseña");
                                    if (contraseña.equals(admin.buscarProveedor(contraseña).getContraseña())) {
                                        String id="";
                                        do {
                                            try{ 
                                            System.out.println("Los productos que tenemos en venta son "+admin.infoProductos());
                                            id=JOptionPane.showInputDialog("Escriba el id del producto que trae y despues seleccione las unidades que trae el producto,Si desea finalizar la entrega presione 3");
                                            if (admin.buscarProducto(id)!=null) {
                                                int cantidad=Integer.parseInt(JOptionPane.showInputDialog("Escriba la cantidad que tiene del producto"));
                                                admin.buscarProducto(id).setUnidades(admin.buscarProducto(id).getUnidades()+cantidad);
                                            }else if(!id.equals("3")){
                                                JOptionPane.showMessageDialog(null, "El producto no se encontro");
                                            }
                                            }catch(NumberFormatException t){
                                                JOptionPane.showMessageDialog(null, "El dato numerico no puede ser nada o letra "+t);
                                            }catch(InputMismatchException k){
                                                JOptionPane.showMessageDialog(null,"La entrada no corresponde al tipo de datos "+ k);
                                            }catch(NullPointerException j){
                                                JOptionPane.showMessageDialog(null, "El valor no puede ser nulo s"+j);
                                            }
                                        } while (!id.equals("3"));
                                        writeProductos.SaveFiles("Productos.txt", admin.getListaProductostotales());
                                    }else{
                                        JOptionPane.showMessageDialog(null, "Proveedor no encontrado");
                                    }
                                    break;
                            
                                case 2:
                                    String nombre=JOptionPane.showInputDialog("Escriba su nombre");
                                    String email=JOptionPane.showInputDialog("Escriba su email");
                                    String contraseñaUser=JOptionPane.showInputDialog("Escriba su contraseña");
                                    admin.añadirCliente(new Cliente(nombre, email, contraseñaUser));
                                    WriteClientes.SaveFiles("Proveedores.txt", admin.getListaClientes());
                                    break;
                            }
                        } while (user!=0);
                        break;
                }
            } while (user!=3);
        }catch(OperacionInvalida e){
            JOptionPane.showMessageDialog(null, e);
        }catch(NumberFormatException t){
            JOptionPane.showMessageDialog(null, "El dato numerico no puede ser nada o letra "+t);
        }catch(InputMismatchException k){
            JOptionPane.showMessageDialog(null,"La entrada no corresponde al tipo de datos "+ k);
        }catch(NullPointerException j){
            JOptionPane.showMessageDialog(null, "El valor no puede ser nulo s"+j);
        }catch(IOException p){
            JOptionPane.showMessageDialog(null,p);
        }
        }
}
