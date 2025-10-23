package SRC.Model.Excepciones;

public class ProductoNoEncontrado extends Exception {
    public ProductoNoEncontrado(String mensaje){
        super(mensaje);
    }
}
