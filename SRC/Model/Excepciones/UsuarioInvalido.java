package SRC.Model.Excepciones;

public class UsuarioInvalido extends Exception {
    public UsuarioInvalido(String mensaje){
        super(mensaje);
    }
}
