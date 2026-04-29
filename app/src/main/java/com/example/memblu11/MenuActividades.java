package com.example.memblu11;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONException;
import org.json.JSONObject;

public class MenuActividades extends AppCompatActivity {

    private TextView textViewTareasCompletadas, textViewTareasPendientes, textViewTareasCanceladas, textViewTareasIncompletas;
    private RequestQueue requestQueue;
    private int idPaciente;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_actividades_menu);

        ImageView imageView27 = findViewById(R.id.mispacientes);
        ImageView imageView4 = findViewById(R.id.mas);
        ImageView imageView23 = findViewById(R.id.imageView23);
        ImageView imageView7 = findViewById(R.id.imageView23);
        TextView veractividades = findViewById(R.id.vertodas);
        ImageView box = findViewById(R.id.box);
        ImageView box1 = findViewById(R.id.box1);
        ImageView box2 = findViewById(R.id.box2);
        ImageView box3 = findViewById(R.id.box3);
        textViewTareasCompletadas = findViewById(R.id.txtcompletenumber);
        textViewTareasPendientes = findViewById(R.id.txtpendingnumber);
        textViewTareasIncompletas = findViewById(R.id.txtincompletenumber);
        textViewTareasCanceladas = findViewById(R.id.txtcancelnumber);

        requestQueue = Volley.newRequestQueue(this);

        idPaciente = obtenerIdPaciente(); // Asegúrate de obtener el idPaciente correctamente

        if (idPaciente != -1) {
            obtenerTareasCompletadasHoy();
            obtenerTareasPendientesHoy();
            obtenerTareasCanceladas();
            obtenerTareasIncompletas();
        } else {
            Toast.makeText(this, "ID de paciente no válido.", Toast.LENGTH_SHORT).show();
        }



        // Configurar el listener para el evento de clic en el ImageView
        imageView27.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Crear un Intent para iniciar la nueva actividad
                Intent intent = new Intent(MenuActividades.this, ListaJuegos.class);
                startActivity(intent); // Iniciar la nueva actividad
            }
        });

        imageView7.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Crear un Intent para iniciar la nueva actividad
                Intent intent = new Intent(MenuActividades.this, ActividadPrincipalPaciente.class);
                startActivity(intent); // Iniciar la nueva actividad
            }
        });

        imageView4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Crear un Intent para iniciar la nueva actividad
                Intent intent = new Intent(MenuActividades.this, Galeria.class);
                startActivity(intent); // Iniciar la nueva actividad
            }
        });

        imageView23.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Crear un Intent para iniciar la nueva actividad
                Intent intent = new Intent(MenuActividades.this, ActividadPrincipalPaciente.class);
                startActivity(intent); // Iniciar la nueva actividad
            }
        });

        box.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Crear un Intent para iniciar la nueva actividad
                Intent intent = new Intent(MenuActividades.this, ActividadesCompletadas.class);
                startActivity(intent); // Iniciar la nueva actividad
            }
        });

        box1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Crear un Intent para iniciar la nueva actividad
                Intent intent = new Intent(MenuActividades.this, ActividadesPendientes.class);
                startActivity(intent); // Iniciar la nueva actividad
            }
        });

        box2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Crear un Intent para iniciar la nueva actividad
                Intent intent = new Intent(MenuActividades.this, ActividadesIncompletas.class);
                startActivity(intent); // Iniciar la nueva actividad
            }
        });

        box3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Crear un Intent para iniciar la nueva actividad
                Intent intent = new Intent(MenuActividades.this, ActividadesCanceladas.class);
                startActivity(intent); // Iniciar la nueva actividad
            }
        });

        veractividades.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Crear un Intent para iniciar la nueva actividad
                Intent intent = new Intent(MenuActividades.this, TodasActividades.class);
                startActivity(intent); // Iniciar la nueva actividad
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (idPaciente != -1) {
            obtenerTareasCompletadasHoy();
            obtenerTareasPendientesHoy();
            obtenerTareasCanceladas();
        }
    }

    private void obtenerTareasCompletadasHoy() {
        String url = "https://orangered-guanaco-980027.hostingersite.com/obtener_numero_completadas.php?idPaciente=" + idPaciente;

        StringRequest stringRequest = new StringRequest(Request.Method.GET, url,
                response -> {
                    try {
                        JSONObject jsonObject = new JSONObject(response);
                        String status = jsonObject.getString("status");

                        if (status.equals("success")) {
                            int completadasHoy = jsonObject.getInt("completadasHoy");
                            textViewTareasCompletadas.setText("" + completadasHoy);
                        } else {
                            Toast.makeText(this, "Error al obtener las tareas completadas.", Toast.LENGTH_SHORT).show();
                        }
                    } catch (JSONException e) {
                        e.printStackTrace();
                        Toast.makeText(this, "Error al procesar la respuesta: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                },
                error -> Toast.makeText(this, "Error de conexión: " + error.getMessage(), Toast.LENGTH_SHORT).show());

        requestQueue.add(stringRequest);
    }


    private void obtenerTareasPendientesHoy() {
        String url = "https://orangered-guanaco-980027.hostingersite.com/obtener_numero_pendientes.php?idPaciente=" + idPaciente;

        StringRequest stringRequest = new StringRequest(Request.Method.GET, url,
                response -> {
                    try {
                        JSONObject jsonObject = new JSONObject(response);
                        String status = jsonObject.getString("status");

                        if (status.equals("success")) {
                            int pendientesHoy = jsonObject.getInt("pendientesHoy");
                            textViewTareasPendientes.setText("" + pendientesHoy);
                        } else {
                            Toast.makeText(this, "Error al obtener las tareas pendientes.", Toast.LENGTH_SHORT).show();
                        }
                    } catch (JSONException e) {
                        e.printStackTrace();
                        Toast.makeText(this, "Error al procesar la respuesta: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                },
                error -> Toast.makeText(this, "Error de conexión: " + error.getMessage(), Toast.LENGTH_SHORT).show());

        requestQueue.add(stringRequest);
    }

    private void obtenerTareasIncompletas() {
        String url = "https://orangered-guanaco-980027.hostingersite.com/obtener_numero_incompletas.php?idPaciente=" + idPaciente;

        StringRequest stringRequest = new StringRequest(Request.Method.GET, url,
                response -> {
                    try {
                        JSONObject jsonObject = new JSONObject(response);
                        String status = jsonObject.getString("status");

                        if (status.equals("success")) {
                            int incompletasHoy = jsonObject.getInt("incompletasHoy");
                            textViewTareasIncompletas.setText("" + incompletasHoy);
                        } else {
                            Toast.makeText(this, "Error al obtener las tareas pendientes.", Toast.LENGTH_SHORT).show();
                        }
                    } catch (JSONException e) {
                        e.printStackTrace();
                        Toast.makeText(this, "Error al procesar la respuesta: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                },
                error -> Toast.makeText(this, "Error de conexión: " + error.getMessage(), Toast.LENGTH_SHORT).show());

        requestQueue.add(stringRequest);
    }

    private void obtenerTareasCanceladas() {
        String url = "https://orangered-guanaco-980027.hostingersite.com/obtener_numero_canceladas.php?idPaciente=" + idPaciente;

        StringRequest stringRequest = new StringRequest(Request.Method.GET, url,
                response -> {
                    try {
                        JSONObject jsonObject = new JSONObject(response);
                        String status = jsonObject.getString("status");

                        if (status.equals("success")) {
                            int canceladasHoy = jsonObject.getInt("canceladasHoy");
                            textViewTareasCanceladas.setText("" + canceladasHoy);
                        } else {
                            Toast.makeText(this, "Error al obtener las tareas pendientes.", Toast.LENGTH_SHORT).show();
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
        int idUsuario = sharedPreferences.getInt("idUsuario", -1);
        if (idUsuario == -1) {
            Toast.makeText(this, "Error: ID del usuario no encontrado.", Toast.LENGTH_SHORT).show();
        }
        return idUsuario;
    }

}
