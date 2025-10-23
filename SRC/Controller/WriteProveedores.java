package SRC.Controller;

import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;
import javax.swing.JOptionPane;
import SRC.Model.Proveedor;

public class WriteProveedores {
    public static void SaveFiles(String pathFile,List<Proveedor>newListProveedores) throws IOException{
        try(BufferedWriter bufferedWriter= new BufferedWriter(new FileWriter(pathFile))) {
            for (Proveedor proveedor : newListProveedores) {
                String valores= proveedor.getNombre()+","+proveedor.getEmail()+","+proveedor.getContraseña();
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
