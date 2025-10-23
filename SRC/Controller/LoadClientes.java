package SRC.Controller;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

import SRC.Model.Cliente;

public class LoadClientes {
    public static ArrayList<Cliente> LoaderClientes(String pathFile){
            ArrayList<Cliente> clientes=new ArrayList<>();

            try(BufferedReader buffer_reader=new BufferedReader(new FileReader(pathFile))){
                String line;
                while ((line=buffer_reader.readLine())!=null){

                    String[]values=line.split(",");
                    String nombreCliente=values[0];
                    String email=values[1];
                    String contraseña=values[2];

                    clientes.add(new Cliente(nombreCliente, email, contraseña));
                }
            } catch (FileNotFoundException e) {
                e.printStackTrace();
            } catch (IOException e) {
                System.out.println("There is a problem loading the file"+ e.getMessage());
            }
            return clientes;
        }
}
