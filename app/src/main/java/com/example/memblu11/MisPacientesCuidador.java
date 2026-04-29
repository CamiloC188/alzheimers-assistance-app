package com.example.memblu11;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.Gravity;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MisPacientesCuidador extends AppCompatActivity {

    private EditText searchPaciente;
    private ListView listViewPacientes;
    private TableLayout tablePacientesAsignados;
    private RequestQueue requestQueue;
    private ArrayAdapter<String> adapter;
    private List<String> nombresPacientes; // Lista para mostrar nombres de pacientes en ListView
    private List<Integer> idsPacientes; // Lista para almacenar los ids de los pacientes
    private int idUsuario; // ID del usuario cuidador

    private static final String URL_PACIENTES = "https://orangered-guanaco-980027.hostingersite.com/obtener_pacientes.php"; // Cambia a tu URL
    private static final String URL_ASIGNAR = "https://orangered-guanaco-980027.hostingersite.com/asignar_paciente.php"; // Cambia a tu URL
    private static final String URL_ELIMINAR = "https://orangered-guanaco-980027.hostingersite.com/eliminar_asignacion_paciente.php"; // URL para eliminar asignación
    private static final String URL_PACIENTES_ASIGNADOS = "https://orangered-guanaco-980027.hostingersite.com/obtener_pacientes_asignados.php"; // URL para obtener pacientes asignados

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mis_pacientes_cuidador);

        searchPaciente = findViewById(R.id.searchPaciente);
        listViewPacientes = findViewById(R.id.listViewPacientes);
        tablePacientesAsignados = findViewById(R.id.tablePacientesAsignados);

        requestQueue = Volley.newRequestQueue(this);
        nombresPacientes = new ArrayList<>();
        idsPacientes = new ArrayList<>();

        // Obtener el ID del usuario
        idUsuario = obtenerIdUsuario();

        // Configurar el adaptador para ListView
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, nombresPacientes);
        listViewPacientes.setAdapter(adapter);
        listViewPacientes.setOnItemClickListener((parent, view, position, id) -> {
            int selectedIdPaciente = idsPacientes.get(position);
            asignarPaciente(selectedIdPaciente);
        });

        // Listener para buscar en tiempo real
        searchPaciente.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filtrarPacientes(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        cargarPacientesAsignados(); // Cargar la tabla de pacientes asignados

        // Regresar a actividad anterior
        ImageView imageViewBack = findViewById(R.id.imageViewBack);
        imageViewBack.setOnClickListener(v -> finish());
    }

    private void filtrarPacientes(String query) {
        String url = URL_PACIENTES + "?search=" + query;
        StringRequest stringRequest = new StringRequest(Request.Method.GET, url,
                response -> {
                    try {
                        JSONObject jsonObject = new JSONObject(response);
                        JSONArray pacientesArray = jsonObject.getJSONArray("pacientes");

                        nombresPacientes.clear();
                        idsPacientes.clear();

                        for (int i = 0; i < pacientesArray.length(); i++) {
                            JSONObject paciente = pacientesArray.getJSONObject(i);
                            String nombreCompleto = paciente.getString("nombreCompleto");
                            int idPaciente = paciente.getInt("idUsuario");

                            nombresPacientes.add(nombreCompleto);
                            idsPacientes.add(idPaciente);
                        }

                        adapter.notifyDataSetChanged();
                    } catch (JSONException e) {
                        e.printStackTrace();
                        Toast.makeText(this, "Error al procesar la respuesta: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                },
                error -> Toast.makeText(this, "Error de conexión: " + error.getMessage(), Toast.LENGTH_SHORT).show());

        requestQueue.add(stringRequest);
    }
    private void asignarPaciente(int idPacienteSeleccionado) {
        StringRequest stringRequest = new StringRequest(Request.Method.POST, URL_ASIGNAR,
                response -> {
                    try {
                        JSONObject jsonObject = new JSONObject(response);
                        String status = jsonObject.getString("status");
                        String message = jsonObject.getString("message"); // Captura el mensaje

                        if (status.equals("success")) {
                            Toast.makeText(this, "Paciente asignado correctamente.", Toast.LENGTH_SHORT).show();
                            cargarPacientesAsignados(); // Recargar la lista de pacientes asignados
                        } else if (status.equals("error") && message.equals("El paciente ya ha sido asignado a este cuidador.")) {
                            // Mostrar mensaje específico si el paciente ya tiene cuidador
                            Toast.makeText(this, "Este paciente ya tiene un cuidador asignado.", Toast.LENGTH_SHORT).show();
                        } else {
                            Toast.makeText(this, "Error al asignar el paciente: " + message, Toast.LENGTH_SHORT).show();
                        }
                    } catch (JSONException e) {
                        e.printStackTrace();
                        Toast.makeText(this, "Error al procesar la respuesta: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                },
                error -> Toast.makeText(this, "Error de conexión: " + error.getMessage(), Toast.LENGTH_SHORT).show()) {
            @Override
            protected Map<String, String> getParams() {
                Map<String, String> params = new HashMap<>();
                params.put("idCuidador", String.valueOf(idUsuario));
                params.put("idPaciente", String.valueOf(idPacienteSeleccionado));
                return params;
            }
        };

        requestQueue.add(stringRequest);
    }


    private void eliminarAsignacion(int idPaciente) {
        StringRequest stringRequest = new StringRequest(Request.Method.POST, URL_ELIMINAR,
                response -> {
                    try {
                        JSONObject jsonObject = new JSONObject(response);
                        String status = jsonObject.getString("status");

                        if (status.equals("success")) {
                            Toast.makeText(this, "Asignación eliminada correctamente.", Toast.LENGTH_SHORT).show();
                            cargarPacientesAsignados(); // Recargar la lista de pacientes asignados
                        } else {
                            Toast.makeText(this, "Error al eliminar la asignación.", Toast.LENGTH_SHORT).show();
                        }
                    } catch (JSONException e) {
                        e.printStackTrace();
                        Toast.makeText(this, "Error al procesar la respuesta: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                },
                error -> Toast.makeText(this, "Error de conexión: " + error.getMessage(), Toast.LENGTH_SHORT).show()) {
            @Override
            protected Map<String, String> getParams() {
                Map<String, String> params = new HashMap<>();
                params.put("idCuidador", String.valueOf(idUsuario));
                params.put("idPaciente", String.valueOf(idPaciente));
                return params;
            }
        };

        requestQueue.add(stringRequest);
    }

    private void cargarPacientesAsignados() {
        StringRequest stringRequest = new StringRequest(Request.Method.GET, URL_PACIENTES_ASIGNADOS + "?idCuidador=" + idUsuario,
                response -> {
                    try {
                        JSONObject jsonObject = new JSONObject(response);
                        String status = jsonObject.getString("status");

                        // Limpiar la tabla antes de agregar los pacientes asignados
                        tablePacientesAsignados.removeViews(1, tablePacientesAsignados.getChildCount() - 1);

                        if (status.equals("success")) {
                            JSONArray pacientesArray = jsonObject.getJSONArray("pacientesAsignados");

                            for (int i = 0; i < pacientesArray.length(); i++) {
                                JSONObject paciente = pacientesArray.getJSONObject(i);
                                String nombreCompleto = paciente.getString("nombreCompleto");
                                String fechaAsignacion = paciente.getString("fechaAsignacion");
                                int idPaciente = paciente.getInt("idPaciente");

                                TableRow tableRow = new TableRow(this);

                                // Nombre
                                TextView textViewNombre = new TextView(this);
                                textViewNombre.setText(nombreCompleto);
                                textViewNombre.setTextSize(10);
                                textViewNombre.setPadding(2, 2, 2, 2);
                                textViewNombre.setTextColor(getResources().getColor(android.R.color.black));
                                textViewNombre.setGravity(Gravity.CENTER);

                                // Fecha
                                TextView textViewFecha = new TextView(this);
                                textViewFecha.setText(fechaAsignacion);
                                textViewFecha.setTextSize(10);
                                textViewFecha.setPadding(2, 2, 2, 2);
                                textViewFecha.setTextColor(getResources().getColor(android.R.color.black));
                                textViewFecha.setGravity(Gravity.CENTER);

                                // Botón Eliminar
                                Button buttonEliminar = new Button(this);
                                buttonEliminar.setText("Eliminar");
                                buttonEliminar.setTextSize(9);
                                buttonEliminar.setPadding(2, 2, 2, 2);
                                buttonEliminar.setLayoutParams(new TableRow.LayoutParams(
                                        TableRow.LayoutParams.WRAP_CONTENT,
                                        TableRow.LayoutParams.WRAP_CONTENT,
                                        1.0f));
                                buttonEliminar.setOnClickListener(v -> eliminarAsignacion(idPaciente));

                                tableRow.addView(textViewNombre);
                                tableRow.addView(textViewFecha);
                                tableRow.addView(buttonEliminar);
                                tablePacientesAsignados.addView(tableRow);
                            }

                        } else {
                            Toast.makeText(this, "No se encontraron pacientes asignados.", Toast.LENGTH_SHORT).show();
                        }
                    } catch (JSONException e) {
                        e.printStackTrace();
                        Toast.makeText(this, "Error al procesar la respuesta: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                },
                error -> Toast.makeText(this, "Error de conexión: " + error.getMessage(), Toast.LENGTH_SHORT).show());

        requestQueue.add(stringRequest);
    }

    private int obtenerIdUsuario() {
        SharedPreferences sharedPreferences = getSharedPreferences("MyAppPrefs", MODE_PRIVATE);
        int idUsuario = sharedPreferences.getInt("idUsuario", -1);
        if (idUsuario == -1) {
            Toast.makeText(this, "Error: ID del usuario no encontrado.", Toast.LENGTH_SHORT).show();
        }
        return idUsuario;
    }
}
