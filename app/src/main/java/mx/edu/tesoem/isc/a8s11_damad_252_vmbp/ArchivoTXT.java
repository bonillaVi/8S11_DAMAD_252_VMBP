package mx.edu.tesoem.isc.a8s11_damad_252_vmbp;

import android.content.Context;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayList;

public class ArchivoTXT {

    private final String NomArch = "Datos.txt";
    private ArrayList<String> datos = new ArrayList<>();

    // Leer datos del archivo
    public boolean LeerArchivo(Context ctx) {
        datos.clear(); // limpiar lista antes de leer
        try {
            InputStreamReader archivo = new InputStreamReader(ctx.openFileInput(NomArch));
            BufferedReader br = new BufferedReader(archivo);
            String linea;
            while ((linea = br.readLine()) != null) {
                datos.add(linea);
            }
            br.close();
            archivo.close();
        } catch (IOException ex) {
            // Si no existe el archivo, simplemente retorna true con lista vacía
            return true;
        }
        return true;
    }

    // Escribir datos en el archivo (agregando al final)
    public boolean EscribeArchivo(Context ctx, ArrayList<String> Datos) {
        try {
            // Abrir archivo en modo append para no sobrescribir
            OutputStreamWriter archivo = new OutputStreamWriter(ctx.openFileOutput(NomArch, Context.MODE_APPEND));
            int startIndex = datos.size(); // empezar a escribir solo los nuevos datos
            for (int i = startIndex; i < Datos.size(); i++) {
                archivo.write(Datos.get(i) + "\n");
            }
            archivo.flush();
            archivo.close();
            // actualizar la lista interna con todos los datos
            datos.clear();
            datos.addAll(Datos);
        } catch (IOException ex) {
            return false;
        }
        return true;
    }

    public ArrayList<String> getDatos() {
        return datos;
    }
}
