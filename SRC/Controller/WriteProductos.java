package SRC.Controller;

import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;
import javax.swing.JOptionPane;
import SRC.Model.Productos;

public class WriteProductos {
    public static void SaveFiles(String pathFile,List<Productos>newListProductos) throws IOException{
        try(BufferedWriter bufferedWriter= new BufferedWriter(new FileWriter(pathFile))) {
            for (Productos Productos : newListProductos) {
                String valores= Productos.getId()+","+Productos.getNombre()+","+Productos.getPrecio()+","+Productos.getUnidades();
                bufferedWriter.write(valores);
                bufferedWriter.newLine();
            }
        } catch (FileNotFoundException e) {
            JOptionPane.showMessageDialog(null,"No se encontro el archivo");
        }catch(Exception e){
            JOptionPane.showMessageDialog(null, e, pathFile, 0);
        }

    }
}
