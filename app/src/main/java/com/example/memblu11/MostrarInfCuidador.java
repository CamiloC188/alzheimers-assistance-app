package com.example.memblu11;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MostrarInfCuidador extends AppCompatActivity {

    private TextView textViewNombresMiCui;
    private TextView textViewApellidosMiCui;
    private TextView textViewFecNac;
    private TextView textViewGen;
    private TextView textViewCor;
    private TextView textViewTel;
    private TextView textViewRelaPaci;
    private TextView textViewAñosExpe;
    private ImageView imageViewAtrasInfCui;
    private RequestQueue requestQueue;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mostrar_inf_cuidador);

        //*****************************************************************************
        //                              INICIALIZAR TEXT VIEW
        //*****************************************************************************
        textViewNombresMiCui = findViewById(R.id.textViewNombresMiCui);
        textViewApellidosMiCui = findViewById(R.id.textViewApellidosMiCui);
        textViewFecNac = findViewById(R.id.textViewFecNac);
        textViewGen = findViewById(R.id.textViewGen);
        textViewCor = findViewById(R.id.textViewCor);
        textViewTel = findViewById(R.id.textViewTel);
        textViewRelaPaci = findViewById(R.id.textViewRelaPaci);
        textViewAñosExpe = findViewById(R.id.textViewAñosExpe);
        imageViewAtrasInfCui=findViewById(R.id.imageViewAtrasInfCui);
        requestQueue = Volley.newRequestQueue(this);

        imageViewAtrasInfCui.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed(); // Este método regresa a la actividad anterior
            }
        });

        //*****************************************************************************
        //                              OBTENER ID USUARIO
        //*****************************************************************************
        SharedPreferences sharedPreferences = getSharedPreferences("MyAppPrefs", MODE_PRIVATE);
        int idUsuario = sharedPreferences.getInt("idUsuario", -1);

        if (idUsuario != -1) {
            obtenerIdCuidador(idUsuario);
        } else {
            Toast.makeText(this, "No se pudo obtener el ID de usuario.", Toast.LENGTH_SHORT).show();
        }
    }

    private void obtenerIdCuidador(int idUsuario) {
        String url = "https://orangered-guanaco-980027.hostingersite.com/obteneridcuidador.php?idUsuario=" + idUsuario;

        JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(Request.Method.GET, url, null,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        try {
                            if (response.has("idCuidador")) {
                                int idCuidador = response.getInt("idCuidador");
                                obtenerDatosCuidador(idCuidador);
                            } else {
                                String error = response.getString("error");
                                Toast.makeText(MostrarInfCuidador.this, error, Toast.LENGTH_SHORT).show();
                            }
                        } catch (JSONException e) {
                            e.printStackTrace();
                            Toast.makeText(MostrarInfCuidador.this, "Error en la respuesta del servidor.", Toast.LENGTH_SHORT).show();
                        }
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Toast.makeText(MostrarInfCuidador.this, "Error de conexión: " + error.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                });

        requestQueue.add(jsonObjectRequest);
    }
    private void obtenerDatosCuidador(int idCuidador) {
        String url = "https://orangered-guanaco-980027.hostingersite.com/obtenerinfcuidadorparapaci.php?idCuidador=" + idCuidador;

        JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(Request.Method.GET, url, null,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        try {
                            if (response.has("nombre")) {
                                // Datos de la tabla `usuario`
                                String nombre = response.getString("nombre");
                                String nombre2 = response.getString("nombre2");
                                String apellido = response.getString("apellido");
                                String apellido2 = response.getString("apellido2");
                                String fechaNacimiento = response.getString("fechaNacimiento");
                                String genero = response.getString("genero");
                                String correo = response.getString("correo");

                                // Datos de la tabla `informacion_cuidador`
                                String telefono = response.getString("telefono");
                                String relacionPaciente = response.getString("relacionPaciente");
                                String experiencia = response.getString("experiencia");

                                // Asignar los valores a los TextViews
                                textViewNombresMiCui.setText(nombre + " " + nombre2);
                                textViewApellidosMiCui.setText(apellido + " " + apellido2);
                                textViewFecNac.setText(fechaNacimiento);
                                textViewGen.setText(genero);
                                textViewCor.setText(correo);
                                textViewTel.setText(telefono);
                                textViewRelaPaci.setText(relacionPaciente);
                                textViewAñosExpe.setText(experiencia);
                            } else {
                                String error = response.getString("error");
                                Toast.makeText(MostrarInfCuidador.this, error, Toast.LENGTH_SHORT).show();
                            }
                        } catch (JSONException e) {
                            e.printStackTrace();
                            Toast.makeText(MostrarInfCuidador.this, "Error en la respuesta del servidor.", Toast.LENGTH_SHORT).show();
                        }
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Toast.makeText(MostrarInfCuidador.this, "Error de conexión: " + error.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                });

        requestQueue.add(jsonObjectRequest);
    }



}