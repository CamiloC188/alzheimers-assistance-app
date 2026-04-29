package com.example.memblu11;

import androidx.appcompat.app.AppCompatActivity;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.cardview.widget.CardView;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class ActividadesCanceladas extends AppCompatActivity {
    private LinearLayout linearActividadesCanceladas;
    private RequestQueue requestQueue;
    private int idPaciente;

    private static final String URL_VER_ACTIVIDADES_CANCELADAS = "https://orangered-guanaco-980027.hostingersite.com/ver_actividades_canceladas.php";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_actividades_canceladas);

        linearActividadesCanceladas = findViewById(R.id.linearActividadesCanceladas);
        requestQueue = Volley.newRequestQueue(this);

        idPaciente = obtenerIdPaciente();

        // Regresar a actividad anterior
        ImageView imageViewBack = findViewById(R.id.imageViewBack);
        imageViewBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish(); // Termina la actividad actual y regresa a la anterior
            }
        });

        if (idPaciente != -1) {
            cargarActividadesCanceladas();
        } else {
            Toast.makeText(this, "ID de paciente no válido.", Toast.LENGTH_SHORT).show();
        }
    }

    private void cargarActividadesCanceladas() {
        String url = URL_VER_ACTIVIDADES_CANCELADAS + "?idPaciente=" + idPaciente;

        StringRequest stringRequest = new StringRequest(Request.Method.GET, url,
                response -> {
                    try {
                        JSONObject jsonObject = new JSONObject(response);
                        String status = jsonObject.getString("status");

                        if (status.equals("success")) {
                            JSONArray actividadesArray = jsonObject.getJSONArray("actividades");

                            linearActividadesCanceladas.removeAllViews();

                            for (int i = 0; i < actividadesArray.length(); i++) {
                                JSONObject actividad = actividadesArray.getJSONObject(i);
                                String nombreActividad = actividad.getString("nombreActividad");
                                String descripcionActividad = actividad.getString("descripcionActividad");
                                String fechaActividad = actividad.getString("fechaActividad");
                                String razonCancelacion = actividad.getString("razonCancelacion");

                                // Crear un CardView para cada actividad cancelada
                                CardView cardView = new CardView(this);
                                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(
                                        LinearLayout.LayoutParams.MATCH_PARENT,
                                        LinearLayout.LayoutParams.WRAP_CONTENT
                                );
                                layoutParams.setMargins(16, 16, 16, 16);
                                cardView.setLayoutParams(layoutParams);
                                cardView.setRadius(16);
                                cardView.setCardBackgroundColor(Color.parseColor("#939d9d"));
                                cardView.setPadding(15, 15, 15, 15);
                                cardView.setCardElevation(8);

                                // Crear un layout vertical dentro del CardView para los datos de la actividad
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

                                // Línea 4: Estado "Cancelada"
                                LinearLayout lineaEstado = new LinearLayout(this);
                                lineaEstado.setOrientation(LinearLayout.HORIZONTAL);
                                TextView textViewCompletado = new TextView(this);
                                textViewCompletado.setText("Cancelada ");
                                textViewCompletado.setTextColor(Color.BLACK);
                                textViewCompletado.setTextSize(20);
                                textViewCompletado.setTypeface(Typeface.create("sans-serif-medium", Typeface.NORMAL));
                                lineaEstado.addView(textViewCompletado);
                                actividadLayout.addView(lineaEstado);

                                // Línea 5: Razón de cancelación
                                LinearLayout lineaRazon = new LinearLayout(this);
                                lineaRazon.setOrientation(LinearLayout.HORIZONTAL);
                                TextView textViewRazon = new TextView(this);
                                textViewRazon.setText("Razón de cancelación: ");
                                textViewRazon.setTextSize(20);
                                textViewRazon.setTextColor(Color.parseColor("#000000"));
                                textViewRazon.setTypeface(Typeface.create("sans-serif-black", Typeface.NORMAL));
                                lineaRazon.addView(textViewRazon);

                                TextView textViewRazonCancelacion = new TextView(this);
                                textViewRazonCancelacion.setText(razonCancelacion);
                                textViewRazonCancelacion.setTextSize(20);
                                textViewRazonCancelacion.setTextColor(Color.parseColor("#000000"));
                                textViewRazonCancelacion.setTypeface(Typeface.create("sans-serif", Typeface.NORMAL));
                                lineaRazon.addView(textViewRazonCancelacion);

                                actividadLayout.addView(lineaRazon);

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

                                // Añadir el layout de la actividad al CardView
                                cardView.addView(actividadLayout);

                                // Añadir el CardView al LinearLayout principal
                                linearActividadesCanceladas.addView(cardView);
                            }

                        } else {
                            Toast.makeText(this, "No se encontraron actividades canceladas para este paciente.", Toast.LENGTH_SHORT).show();
                        }
                    } catch (JSONException e) {
                        e.printStackTrace();
                        Toast.makeText(this, "Error al procesar la respuesta: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                },
                error -> Toast.makeText(this, "Error de conexión: " + error.getMessage(), Toast.LENGTH_SHORT).show());

        requestQueue.add(stringRequest);
    }


    private int obtenerIdPaciente() {
        SharedPreferences sharedPreferences = getSharedPreferences("MyAppPrefs", MODE_PRIVATE);
        return sharedPreferences.getInt("idUsuario", -1);
    }
}
