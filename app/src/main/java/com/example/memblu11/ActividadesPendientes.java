package com.example.memblu11;

import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;

public class ActividadesPendientes extends AppCompatActivity {

    private LinearLayout linearActividades;
    private RequestQueue requestQueue;
    private int idPaciente;

    private static final String URL_VER_ACTIVIDADES = "https://orangered-guanaco-980027.hostingersite.com/ver_actividades_pendientes.php";
    private static final String URL_COMPLETAR_ACTIVIDAD = "https://orangered-guanaco-980027.hostingersite.com/completar_actividad.php";
    private static final String URL_CANCELAR_ACTIVIDAD = "https://orangered-guanaco-980027.hostingersite.com/cancelar_actividad.php";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_actividades_pendientes);

        linearActividades = findViewById(R.id.linearActividades);
        requestQueue = Volley.newRequestQueue(this);
        idPaciente = obtenerIdPaciente();

        ImageView imageViewBack = findViewById(R.id.imageViewBack);
        imageViewBack.setOnClickListener(v -> finish());

        if (idPaciente != -1) {
            cargarActividadesPaciente();
        } else {
            Toast.makeText(this, "ID de paciente no válido.", Toast.LENGTH_SHORT).show();
        }
    }

    private void cargarActividadesPaciente() {
        String url = URL_VER_ACTIVIDADES + "?idPaciente=" + idPaciente;

        StringRequest stringRequest = new StringRequest(Request.Method.GET, url,
                response -> {
                    try {
                        JSONObject jsonObject = new JSONObject(response);
                        if (jsonObject.getString("status").equals("success")) {
                            JSONArray actividadesArray = jsonObject.getJSONArray("actividades");
                            linearActividades.removeAllViews();

                            for (int i = 0; i < actividadesArray.length(); i++) {
                                JSONObject actividad = actividadesArray.getJSONObject(i);
                                String nombreActividad = actividad.getString("nombreActividad");
                                String descripcionActividad = actividad.getString("descripcionActividad"); // Extraemos la descripción
                                String fechaActividad = actividad.getString("fechaActividad");
                                String horaInicio = actividad.getString("horainicio");
                                String horaFin = actividad.getString("horafin");
                                int estadoInt = actividad.getInt("estado");
                                boolean estado = (estadoInt == 1);
                                int idActividad = actividad.getInt("idActividad");

                                // Crear la tarjeta de actividad
                                CardView cardView = new CardView(this);
                                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(
                                        LinearLayout.LayoutParams.MATCH_PARENT,
                                        LinearLayout.LayoutParams.WRAP_CONTENT
                                );
                                layoutParams.setMargins(16, 16, 16, 16);
                                cardView.setLayoutParams(layoutParams);
                                cardView.setCardBackgroundColor(Color.parseColor("#939d9d"));
                                cardView.setRadius(16);
                                cardView.setPadding(15, 15, 15, 15);
                                cardView.setCardElevation(8);

                                // Layout para la información de la actividad
                                LinearLayout actividadLayout = new LinearLayout(this);
                                actividadLayout.setOrientation(LinearLayout.VERTICAL);

                                LinearLayout linea = new LinearLayout(this);
                                linea.setOrientation(LinearLayout.HORIZONTAL);
                                TextView textView1 = new TextView(this);
                                textView1.setText("");
                                textView1.setTextSize(10);
                                textView1.setTextColor(Color.parseColor("#000000"));
                                textView1.setTypeface(Typeface.create("sans-serif-black", Typeface.NORMAL));
                                linea.addView(textView1);

                                // Agregar la línea al layout principal
                                actividadLayout.addView(linea);

                                // Línea 1: Actividad
                                LinearLayout linea1 = new LinearLayout(this);
                                linea1.setOrientation(LinearLayout.HORIZONTAL);
                                TextView textViewActividadLabel = new TextView(this);
                                textViewActividadLabel.setText("Actividad " + (i + 1) + ": ");
                                textViewActividadLabel.setTextSize(22);
                                textViewActividadLabel.setTextColor(Color.parseColor("#000000"));
                                textViewActividadLabel.setTypeface(Typeface.create("sans-serif-black", Typeface.NORMAL));
                                linea1.addView(textViewActividadLabel);

                                TextView textViewNombre = new TextView(this);
                                textViewNombre.setText(nombreActividad);
                                textViewNombre.setTextSize(22);
                                textViewNombre.setTextColor(Color.parseColor("#000000"));
                                textViewNombre.setTypeface(Typeface.create("sans-serif-black", Typeface.NORMAL));
                                linea1.addView(textViewNombre);

                                // Agregar la línea al layout principal
                                actividadLayout.addView(linea1);

                                // Línea 4: Descripción
                                LinearLayout lineaDescripcion = new LinearLayout(this);
                                lineaDescripcion.setOrientation(LinearLayout.HORIZONTAL);
                                TextView textViewDescripcion = new TextView(this);
                                textViewDescripcion.setText("Descripción: ");
                                textViewDescripcion.setTextSize(20);
                                textViewDescripcion.setTextColor(Color.BLACK);
                                textViewDescripcion.setTypeface(Typeface.create("sans-serif-black", Typeface.NORMAL));
                                lineaDescripcion.addView(textViewDescripcion);

                                TextView textViewDescripcionActividad = new TextView(this);
                                textViewDescripcionActividad.setText(descripcionActividad);
                                textViewDescripcionActividad.setTextSize(20);
                                textViewDescripcionActividad.setTextColor(Color.parseColor("#000000"));
                                textViewDescripcionActividad.setTypeface(Typeface.create("sans-serif", Typeface.NORMAL));
                                lineaDescripcion.addView(textViewDescripcionActividad);

                                // Agregar la línea al layout principal
                                actividadLayout.addView(lineaDescripcion);

                                // Línea 2: Fecha
                                LinearLayout linea2 = new LinearLayout(this);
                                linea2.setOrientation(LinearLayout.HORIZONTAL);
                                TextView textViewFecha = new TextView(this);
                                textViewFecha.setText("Fecha: ");
                                textViewFecha.setTextSize(20);
                                textViewFecha.setTextColor(Color.parseColor("#000000"));
                                textViewFecha.setTypeface(Typeface.create("sans-serif-black", Typeface.NORMAL));
                                linea2.addView(textViewFecha);

                                TextView textViewFechaActividad = new TextView(this);
                                textViewFechaActividad.setText(fechaActividad);
                                textViewFechaActividad.setTextSize(20);
                                textViewFechaActividad.setTextColor(Color.parseColor("#000000"));
                                textViewFechaActividad.setTypeface(Typeface.create("sans-serif", Typeface.NORMAL));
                                linea2.addView(textViewFechaActividad);

                                // Agregar la línea al layout principal
                                actividadLayout.addView(linea2);

                                // Línea 3: Horario
                                LinearLayout linea3 = new LinearLayout(this);
                                linea3.setOrientation(LinearLayout.HORIZONTAL);
                                TextView textViewHora = new TextView(this);
                                textViewHora.setText("Desde " + horaInicio + " hasta " + horaFin);
                                textViewHora.setTextColor(Color.BLACK);
                                textViewHora.setTextSize(20);
                                textViewHora.setTypeface(Typeface.create("sans-serif-medium", Typeface.NORMAL));
                                linea3.addView(textViewHora);

                                // Agregar la línea al layout principal
                                actividadLayout.addView(linea3);


                                // CheckBox para completar la actividad
                                CheckBox checkBoxCompletada = new CheckBox(this);
                                checkBoxCompletada.setText("Completada");
                                checkBoxCompletada.setChecked(estado);
                                checkBoxCompletada.setTextColor(Color.BLACK);
                                checkBoxCompletada.setTextSize(20);

                                // Listener para completar actividad
                                checkBoxCompletada.setOnCheckedChangeListener((buttonView, isChecked) -> {
                                    if (isChecked) {
                                        completarActividad(idActividad, cardView);
                                        Toast.makeText(this, "Se ha completado la actividad", Toast.LENGTH_SHORT).show();
                                    }
                                });
                                actividadLayout.addView(checkBoxCompletada);

                                // Botón para cancelar la actividad
                                Button cancelarButton = new Button(this);
                                cancelarButton.setText("Cancelar Actividad");
                                cancelarButton.setTextColor(Color.BLACK);
                                cancelarButton.setTypeface(Typeface.DEFAULT_BOLD);
                                cancelarButton.setOnClickListener(v -> {
                                    cancelarActividad(idActividad);
                                });
                                actividadLayout.addView(cancelarButton);

                                LinearLayout lineafin = new LinearLayout(this);
                                lineafin.setOrientation(LinearLayout.HORIZONTAL);
                                TextView textView2 = new TextView(this);
                                textView2.setText("");
                                textView2.setTextSize(10);
                                textView2.setTextColor(Color.parseColor("#FFFFFF"));
                                textView2.setTypeface(Typeface.create("sans-serif-black", Typeface.NORMAL));
                                lineafin.addView(textView2);

                                // Agregar la línea al layout principal
                                actividadLayout.addView(lineafin);

                                // Añadir el layout de actividad al CardView y luego al LinearLayout principal
                                cardView.addView(actividadLayout);
                                linearActividades.addView(cardView);
                            }
                        } else {
                            Toast.makeText(this, "No se encontraron actividades para este paciente.", Toast.LENGTH_SHORT).show();
                        }
                    } catch (JSONException e) {
                        e.printStackTrace();
                        Toast.makeText(this, "Error al procesar la respuesta: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                },
                error -> Toast.makeText(this, "Error de conexión: " + error.getMessage(), Toast.LENGTH_SHORT).show());

        requestQueue.add(stringRequest);
    }


    private void completarActividad(int idActividad, CardView cardView) {
        StringRequest stringRequest = new StringRequest(Request.Method.POST, URL_COMPLETAR_ACTIVIDAD,
                response -> {
                    try {
                        JSONObject jsonObject = new JSONObject(response);
                        if (jsonObject.getString("status").equals("success")) {
                            linearActividades.removeView(cardView); // Remover la tarjeta al completar
                        } else {
                            Toast.makeText(this, "Error al completar la actividad.", Toast.LENGTH_SHORT).show();
                        }
                    } catch (JSONException e) {
                        e.printStackTrace();
                        Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                },
                error -> Toast.makeText(this, "Error de conexión: " + error.getMessage(), Toast.LENGTH_SHORT).show()) {
            @Override
            protected Map<String, String> getParams() {
                Map<String, String> params = new HashMap<>();
                params.put("idActividad", String.valueOf(idActividad));
                params.put("estado", "true");
                return params;
            }
        };
        requestQueue.add(stringRequest);
    }

    // Método para cancelar una actividad con diálogo de razón
    private void cancelarActividad(int idActividad) {
        // Crear un AlertDialog para preguntar la razón de cancelación
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Cancelar Actividad");
        builder.setMessage("Por favor, ingresa la razón de la cancelación:");

        // Agregar un EditText al diálogo para ingresar la razón
        final EditText inputRazon = new EditText(this);
        inputRazon.setHint("Escribe aquí la razón...");
        builder.setView(inputRazon);

        // Configurar el botón de cancelar del diálogo
        builder.setNegativeButton("Cancelar", (dialog, which) -> dialog.dismiss());

        // Configurar el botón de aceptar del diálogo
        builder.setPositiveButton("Aceptar", (dialog, which) -> {
            String razonCancelacion = inputRazon.getText().toString().trim();

            if (!razonCancelacion.isEmpty()) {
                // Enviar la solicitud para cancelar la actividad con la razón
                enviarCancelacion(idActividad, razonCancelacion);
            } else {
                Toast.makeText(this, "Por favor, ingresa una razón válida.", Toast.LENGTH_SHORT).show();
            }
        });

        // Mostrar el diálogo
        builder.show();
    }

    // Método para enviar la solicitud de cancelación al servidor
    private void enviarCancelacion(int idActividad, String razonCancelacion) {
        StringRequest stringRequest = new StringRequest(Request.Method.POST, URL_CANCELAR_ACTIVIDAD,
                response -> {
                    try {
                        JSONObject jsonObject = new JSONObject(response);
                        String status = jsonObject.getString("status");

                        if (status.equals("success")) {
                            Toast.makeText(this, jsonObject.getString("message"), Toast.LENGTH_SHORT).show();
                            // Refrescar la lista de actividades para eliminar la cancelada
                            cargarActividadesPaciente(); // Actualiza la lista después de la confirmación del servidor
                        } else {
                            Toast.makeText(this, "Error al cancelar la actividad.", Toast.LENGTH_SHORT).show();
                        }
                    } catch (JSONException e) {
                        e.printStackTrace();
                        Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                },
                error -> Toast.makeText(this, "Error de conexión: " + error.getMessage(), Toast.LENGTH_SHORT).show()) {
            @Override
            protected Map<String, String> getParams() {
                Map<String, String> params = new HashMap<>();
                params.put("idActividad", String.valueOf(idActividad));
                params.put("razonCancelacion", razonCancelacion);
                return params;
            }
        };
        requestQueue.add(stringRequest);
    }

    private int obtenerIdPaciente() {
        SharedPreferences sharedPreferences = getSharedPreferences("MyAppPrefs", MODE_PRIVATE);
        return sharedPreferences.getInt("idUsuario", -1);
    }
}

