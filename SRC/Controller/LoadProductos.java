package SRC.Controller;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import SRC.Model.Productos;

public class LoadProductos {
    public static ArrayList<Productos> LoaderProductos(String pathFile){
            ArrayList<Productos> productos=new ArrayList<>();

            try(BufferedReader buffer_reader=new BufferedReader(new FileReader(pathFile))){
                String line;
                while ((line=buffer_reader.readLine())!=null){

                    String[]values=line.split(",");
                    String idProducto=values[0];
                    String nombreProducto=values[1];
                    double precio=Double.parseDouble(values[2]);
                    int unidades=Integer.parseInt(values[3]);

                    productos.add(new Productos(idProducto, nombreProducto, precio, unidades));
                }
            } catch (FileNotFoundException e) {
                e.printStackTrace();
            } catch (IOException e) {
                System.out.println("There is a problem loading the file"+ e.getMessage());
            }
            return productos;
        }
}
