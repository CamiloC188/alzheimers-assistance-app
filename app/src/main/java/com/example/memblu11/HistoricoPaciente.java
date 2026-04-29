package com.example.memblu11;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class HistoricoPaciente extends AppCompatActivity {

    private Spinner getSpinnerPacientesCuidador;
    private RequestQueue requestQueue;
    private List<String> listaNombresPacientes;
    private List<Integer> listaIdsPacientes;
    private TextView textViewNumActPro, textViewNumActRea, textViewProCumPac,textViewCanceladas,textViewIncompletas;
    private ProgressBar progressBarCumplimiento,progressBarCanceladas,progressBarIncompletas;
    private ImageView imageView21;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_historico_paciente);


        // **********************************************************************************************
        //                                          INICIALIZAR CAMPOS
        //***********************************************************************************************

        getSpinnerPacientesCuidador = findViewById(R.id.spinnerPacientesCuidador);
        textViewNumActPro = findViewById(R.id.textViewNumActPro);// Asegúrate de que este ID esté en tu XML
        textViewNumActRea = findViewById(R.id.textViewNumActRea);
        textViewProCumPac = findViewById(R.id.textViewProCumPac);
        textViewCanceladas = findViewById(R.id.textViewCanceladas);
        textViewIncompletas = findViewById(R.id.textViewIncompletas);
        requestQueue = Volley.newRequestQueue(this);
        listaNombresPacientes = new ArrayList<>();
        listaIdsPacientes = new ArrayList<>();
        progressBarCumplimiento = findViewById(R.id.progressBarCumplimiento);
        progressBarCanceladas = findViewById(R.id.progressBarCanceladas);
        progressBarIncompletas = findViewById(R.id.progressBarIncompletas);
        imageView21=findViewById(R.id.imageView21);




        // **********************************************************************************************
        //                               OBTENER IDUSUARIO DESDE SHARE REFERENCES
        //***********************************************************************************************

        SharedPreferences sharedPreferences = getSharedPreferences("MyAppPrefs", MODE_PRIVATE);
        int idCuidador = sharedPreferences.getInt("idUsuario", -1);

        if (idCuidador != -1) {
            obtenerPacientesAsignados(idCuidador);
        } else {
            Toast.makeText(this, "No se pudo obtener el ID del cuidador.", Toast.LENGTH_SHORT).show();
        }

        // **********************************************************************************************
        //                               OBTENER IDPACIENTE SELECCIONADO
        //***********************************************************************************************
        getSpinnerPacientesCuidador.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                int idPacienteSeleccionado = listaIdsPacientes.get(position);
                contarActividadesPaciente(idPacienteSeleccionado);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                textViewNumActPro.setText("");
            }
        });

        imageView21.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed(); // Este método regresa a la actividad anterior
            }
        });


    }

    private void obtenerPacientesAsignados(int idCuidador) {
        String url = "https://orangered-guanaco-980027.hostingersite.com/obtenerpacientesdelcuidador.php?idCuidador=" + idCuidador;

        JsonArrayRequest jsonArrayRequest = new JsonArrayRequest(Request.Method.GET, url, null,
                new Response.Listener<JSONArray>() {
                    @Override
                    public void onResponse(JSONArray response) {
                        try {
                            for (int i = 0; i < response.length(); i++) {
                                JSONObject paciente = response.getJSONObject(i);

                                // Obtener nombres, apellidos y ID del paciente
                                String nombre = paciente.getString("nombre");
                                String nombre2 = paciente.getString("nombre2");
                                String apellido = paciente.getString("apellido");
                                String apellido2 = paciente.getString("apellido2");
                                int idPaciente = paciente.getInt("idPaciente");

                                // Formar el nombre completo y agregar a las listas
                                String nombreCompleto = nombre + " " + nombre2 + " " + apellido + " " + apellido2;
                                listaNombresPacientes.add(nombreCompleto);
                                listaIdsPacientes.add(idPaciente);
                            }

                            // Cargar la lista de nombres en el Spinner
                            ArrayAdapter<String> adapter = new ArrayAdapter<>(HistoricoPaciente.this, android.R.layout.simple_spinner_item, listaNombresPacientes);
                            adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
                            getSpinnerPacientesCuidador.setAdapter(adapter);

                        } catch (JSONException e) {
                            e.printStackTrace();
                            Toast.makeText(HistoricoPaciente.this, "Error en la respuesta del servidor.", Toast.LENGTH_SHORT).show();
                        }
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Toast.makeText(HistoricoPaciente.this, "Error de conexión: " + error.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                });

        requestQueue.add(jsonArrayRequest);
    }

    private void contarActividadesPaciente(int idPaciente) {
        String url = "https://orangered-guanaco-980027.hostingersite.com/contaractividades.php?idPaciente=" + idPaciente;

        JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(Request.Method.GET, url, null,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        try {
                            int cantidadTotal = response.getInt("cantidadTotal");
                            int cantidadRealizadas = response.getInt("cantidadRealizadas");
                            int cantidadCanceladas = response.getInt("cantidadCanceladas");
                            int cantidadIncompletas = response.getInt("cantidadIncompletas");

                            // Mostrar los resultados en los TextViews correspondientes
                            textViewNumActPro.setText(String.valueOf(cantidadTotal));
                            textViewNumActRea.setText(String.valueOf(cantidadRealizadas));
                            textViewCanceladas.setText(String.valueOf(cantidadCanceladas));
                            textViewIncompletas.setText(String.valueOf(cantidadIncompletas));

                            // Calcular el porcentaje de cumplimiento
                            if (cantidadTotal > 0) {
                                int porcentajeCumplido = (cantidadRealizadas * 100) / cantidadTotal;
                                textViewProCumPac.setText(porcentajeCumplido + "%");
                                progressBarCumplimiento.setProgress(porcentajeCumplido);

                                // Calcular el porcentaje de actividades canceladas
                                int porcentajeCanceladas = (cantidadCanceladas * 100) / cantidadTotal;
                                textViewCanceladas.setText(porcentajeCanceladas + "%");
                                progressBarCanceladas.setProgress(porcentajeCanceladas);

                                // Calcular el porcentaje de actividades incompletas
                                int porcentajeIncompletas = (cantidadIncompletas * 100) / cantidadTotal;
                                textViewIncompletas.setText(porcentajeIncompletas + "%");
                                progressBarIncompletas.setProgress(porcentajeIncompletas); // Aquí asignamos el porcentaje al ProgressBar
                            } else {
                                textViewProCumPac.setText("0%");
                                progressBarCumplimiento.setProgress(0);
                                textViewCanceladas.setText("0%");
                                progressBarCanceladas.setProgress(0);
                                textViewIncompletas.setText("0%");
                                progressBarIncompletas.setProgress(0); // Si no hay actividades, el ProgressBar también se pone en 0
                            }

                        } catch (JSONException e) {
                            e.printStackTrace();
                            Toast.makeText(HistoricoPaciente.this, "Error en la respuesta del servidor.", Toast.LENGTH_SHORT).show();
                        }
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Toast.makeText(HistoricoPaciente.this, "Error de conexión: " + error.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                });

        requestQueue.add(jsonObjectRequest);
    }



}



