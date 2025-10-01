package mx.edu.tesoem.isc.a8s11_damad_252_vmbp;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.GridView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class PrincipalActivity extends AppCompatActivity {

    ArrayList<String> datos = new ArrayList<>();
    EditText txtnombre, txtedad, txtcorreo;
    GridView gvdatos;
    ArrayAdapter<String> adaptador;
    int selectedIndex = -1; // para eliminar/editar
    Button btnguardar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_principal);

        txtnombre = findViewById(R.id.txtnombre);
        txtedad = findViewById(R.id.txtedad);
        txtcorreo = findViewById(R.id.txtcorreo);
        gvdatos = findViewById(R.id.gvdatos);
        btnguardar = findViewById(R.id.btnguardar);

        datos = new ArrayList<>();
        cargarinfo();
        Log.i("info", "contenido: " + datos);

        adaptador = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, datos);
        gvdatos.setAdapter(adaptador);

        txtnombre.setEnabled(false);
        txtedad.setEnabled(false);
        txtcorreo.setEnabled(false);

        gvdatos.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                selectedIndex = position;
                Toast.makeText(PrincipalActivity.this, "Posición: " + position, Toast.LENGTH_LONG).show();
                if ((position >= 0) && ((position % 3) == 0)) {
                    txtnombre.setText(datos.get(position));
                    txtedad.setText(datos.get(position + 1));
                    txtcorreo.setText(datos.get(position + 2));
                }
            }
        });
    }

    public void btnnuevo(View v) {
        txtnombre.setText("");
        txtedad.setText("");
        txtcorreo.setText("");
        txtnombre.setEnabled(true);
        txtedad.setEnabled(true);
        txtcorreo.setEnabled(true);

        btnguardar.setVisibility(View.VISIBLE); // mostrar botón Guardar
    }

    public void btnguardar(View v) {
        if (txtnombre.getText().toString().isEmpty() ||
                txtedad.getText().toString().isEmpty() ||
                txtcorreo.getText().toString().isEmpty()) {
            Toast.makeText(this, "Completa todos los campos", Toast.LENGTH_SHORT).show();
            return;
        }

        datos.add(txtnombre.getText().toString());
        datos.add(txtedad.getText().toString());
        datos.add(txtcorreo.getText().toString());

        ArchivoTXT info = new ArchivoTXT();
        if (info.EscribeArchivo(this, datos)) {
            Toast.makeText(this, "Información guardada correctamente", Toast.LENGTH_SHORT).show();
            cargarinfo();
            adaptador.notifyDataSetChanged();
        } else {
            Toast.makeText(this, "Error al guardar la información", Toast.LENGTH_SHORT).show();
        }

        txtnombre.setEnabled(false);
        txtedad.setEnabled(false);
        txtcorreo.setEnabled(false);

        btnguardar.setVisibility(View.GONE); // ocultar botón Guardar
    }

    public void btnedita(View v) {
        txtnombre.setEnabled(true);
        txtedad.setEnabled(true);
        txtcorreo.setEnabled(true);

        Toast.makeText(this, "Ahora puedes editar los datos seleccionados", Toast.LENGTH_SHORT).show();
    }

    public void btnelimina(View v) {
        if (selectedIndex >= 0 && (selectedIndex % 3) == 0) {
            datos.remove(selectedIndex);     // nombre
            datos.remove(selectedIndex);     // edad (índice reacomodado)
            datos.remove(selectedIndex);     // correo
            ArchivoTXT info = new ArchivoTXT();
            info.EscribeArchivo(this, datos);
            adaptador.notifyDataSetChanged();
            Toast.makeText(this, "Dato eliminado", Toast.LENGTH_SHORT).show();
            txtnombre.setText("");
            txtedad.setText("");
            txtcorreo.setText("");
            selectedIndex = -1;
        } else {
            Toast.makeText(this, "Selecciona un registro para eliminar", Toast.LENGTH_SHORT).show();
        }
    }

    public void cargarinfo() {
        ArchivoTXT info = new ArchivoTXT();
        if (info.LeerArchivo(this)) {
            datos.clear();  // limpiar lista actual
            datos.addAll(info.getDatos()); // agregar los datos del archivo
        }
    }
}
