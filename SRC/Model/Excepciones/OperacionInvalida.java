package SRC.Model.Excepciones;

import java.security.PublicKey;

public class OperacionInvalida extends Exception{
    public OperacionInvalida(String mensaje){
        super(mensaje);
    }
}
