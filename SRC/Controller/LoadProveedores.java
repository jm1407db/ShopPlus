package SRC.Controller;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import SRC.Model.Proveedor;

public class LoadProveedores {
    public static ArrayList<Proveedor> LaoderProveedores(String pathFile){
            ArrayList<Proveedor> proveedores=new ArrayList<>();

            try(BufferedReader buffer_reader=new BufferedReader(new FileReader(pathFile))){
                String line;
                while ((line=buffer_reader.readLine())!=null){

                    String[]values=line.split(",");
                    String nombreProveedor=values[0];
                    String email=values[1];
                    String contraseña=values[2];


                    proveedores.add(new Proveedor(nombreProveedor, email, contraseña));
                }
            } catch (FileNotFoundException e) {
                e.printStackTrace();
            } catch (IOException e) {
                System.out.println("There is a problem loading the file"+ e.getMessage());
            }
            return proveedores;
        }
    
}