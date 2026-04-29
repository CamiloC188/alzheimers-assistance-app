package com.example.memblu11;

import android.app.ProgressDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.AsyncTask;
import android.os.Bundle;
import android.util.Log;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CalendarView;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.google.firebase.messaging.FirebaseMessaging;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;

public class ActividadPrincipalPaciente extends AppCompatActivity {
    private TextView tvBienvenida;
    private CalendarView calendarView;
    private ProgressDialog progressDialog;
    private int idUsuario; // Variable para almacenar el idUsuario

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_principal_paciente);

        // Obtener los ImageViews
        ImageView imageView27 = findViewById(R.id.imageView27);
        ImageView imageView4 = findViewById(R.id.imageView4);
        ImageView imageView3 = findViewById(R.id.imageView3);
        ImageView imageViewLogOut = findViewById(R.id.imageViewLogOutP);
        ImageView imageViewInfMiCuidador = findViewById(R.id.imageViewInfMiCuidador);

        tvBienvenida = findViewById(R.id.textView2);

        // Recuperar la información de la sesión del usuario (nombre y idUsuario)
        SharedPreferences sharedPreferences = getSharedPreferences("MyAppPrefs", MODE_PRIVATE);
        String nombreUsuario = sharedPreferences.getString("nombre", "Usuario");
        idUsuario = sharedPreferences.getInt("idUsuario", -1); // Obtener el idUsuario

        // Configurar el CalendarView
        calendarView = findViewById(R.id.calendarView);

        // Configurar el listener para detectar cuando el usuario selecciona una fecha
        calendarView.setOnDateChangeListener((view, year, month, dayOfMonth) -> {
            String fechaSeleccionada = year + "-" + (month + 1) + "-" + dayOfMonth;
            // Llamar a la función para cargar las actividades
            cargarActividades(fechaSeleccionada);
        });

        // Crear un ProgressDialog
        progressDialog = new ProgressDialog(this);
        progressDialog.setMessage("Cargando actividades...");
        progressDialog.setCancelable(false);

        // Mostrar el nombre del usuario en el TextView
        tvBienvenida.setText("¡Bienvenido paciente, " + nombreUsuario + "!");

        // Configurar el listener para los clics en los ImageViews
        imageView27.setOnClickListener(v -> {
            Intent intent = new Intent(ActividadPrincipalPaciente.this, ListaJuegos.class);
            startActivity(intent); // Iniciar la nueva actividad
        });

        imageView4.setOnClickListener(v -> {
            Intent intent = new Intent(ActividadPrincipalPaciente.this, Galeria.class);
            startActivity(intent); // Iniciar la nueva actividad
        });

        imageView3.setOnClickListener(v -> {
            Intent intent = new Intent(ActividadPrincipalPaciente.this, MenuActividades.class);
            startActivity(intent); // Iniciar la nueva actividad
        });

        imageViewInfMiCuidador.setOnClickListener(v -> {
            Intent intent = new Intent(ActividadPrincipalPaciente.this, MostrarInfCuidador.class);
            startActivity(intent); // Iniciar la nueva actividad
        });

        // Configurar el evento de clic en los iconos de emoción
        ImageView sadface = findViewById(R.id.sadface);
        ImageView happyface = findViewById(R.id.happyface2);
        ImageView angryface = findViewById(R.id.angryface);

        sadface.setOnClickListener(v -> {
            // Inflar el diseño del diálogo personalizado
            View dialogView = getLayoutInflater().inflate(R.layout.dialog_cara_triste, null);

            // Crear el AlertDialog
            AlertDialog.Builder builder = new AlertDialog.Builder(ActividadPrincipalPaciente.this);
            builder.setView(dialogView);
            final AlertDialog dialog = builder.create();

            // Configurar el botón de cerrar
            ImageView closeButton = dialogView.findViewById(R.id.closeButton);
            closeButton.setOnClickListener(v1 -> dialog.dismiss()); // Cierra el diálogo

            // Mostrar el diálogo
            dialog.show();
            dialog.getWindow().setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            dialog.getWindow().setGravity(Gravity.CENTER);
        });

        happyface.setOnClickListener(v -> {
            // Inflar el diseño del diálogo personalizado
            View dialogView = getLayoutInflater().inflate(R.layout.dialog_cara_feliz, null);

            // Crear el AlertDialog
            AlertDialog.Builder builder = new AlertDialog.Builder(ActividadPrincipalPaciente.this);
            builder.setView(dialogView);
            final AlertDialog dialog = builder.create();

            // Configurar el botón de cerrar
            ImageView closeButton = dialogView.findViewById(R.id.closeButton);
            closeButton.setOnClickListener(v1 -> dialog.dismiss()); // Cierra el diálogo

            // Mostrar el diálogo
            dialog.show();
            dialog.getWindow().setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            dialog.getWindow().setGravity(Gravity.CENTER);
        });

        angryface.setOnClickListener(v -> {
            // Inflar el diseño del diálogo personalizado
            View dialogView = getLayoutInflater().inflate(R.layout.dialog_cara_brava, null);

            // Crear el AlertDialog
            AlertDialog.Builder builder = new AlertDialog.Builder(ActividadPrincipalPaciente.this);
            builder.setView(dialogView);
            final AlertDialog dialog = builder.create();

            // Configurar el botón de cerrar
            ImageView closeButton = dialogView.findViewById(R.id.closeButton);
            closeButton.setOnClickListener(v1 -> dialog.dismiss()); // Cierra el diálogo

            // Mostrar el diálogo
            dialog.show();
            dialog.getWindow().setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            dialog.getWindow().setGravity(Gravity.CENTER);
        });

        // Configurar el evento de clic para cerrar sesión
        imageViewLogOut.setOnClickListener(v -> {
            SharedPreferences sharedPreferences1 = getSharedPreferences("UserSession", MODE_PRIVATE);
            SharedPreferences.Editor editor = sharedPreferences1.edit();
            editor.clear(); // Elimina los datos de la sesión
            editor.apply();

            // Redirigir al usuario a la pantalla de inicio de sesión
            Intent intent = new Intent(ActividadPrincipalPaciente.this, Login.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK); // Elimina la pila de actividades
            startActivity(intent);
            finish(); // Finaliza la actividad actual
        });
    }

    /*private void obtenerTokenFCM() {
        FirebaseMessaging.getInstance().getToken()
                .addOnCompleteListener(task -> {
                    if (!task.isSuccessful()) {
                        Log.w("FCM", "Fetching FCM registration token failed", task.getException());
                        return;
                    }

                    // Obtener el nuevo token FCM
                    String token = task.getResult();

                    // Enviar este token al servidor y asociarlo con el paciente
                    enviarTokenAlServidor(token);
                });
    }

    private void enviarTokenAlServidor(String token) {
        // URL de tu servidor donde se manejará el almacenamiento del token
        String url = "http://tuservidor.com/api/guardar_token.php";

        // Crear un objeto JSON con el token y el idPaciente
        JSONObject parametros = new JSONObject();
        try {
            // Suponiendo que tienes un idPaciente disponible en tu aplicación
            int idPaciente = obtenerIdPaciente(); // Aquí deberías obtener el idPaciente del usuario o paciente
            parametros.put("idPaciente", idPaciente);
            parametros.put("token", token);
        } catch (JSONException e) {
            e.printStackTrace();
        }

        // Crear una solicitud POST con Volley
        StringRequest stringRequest = new StringRequest(Request.Method.POST, url,
                response -> {
                    // Aquí manejas la respuesta del servidor
                    if (response.equals("success")) {
                        Log.d("FCM", "Token guardado exitosamente en el servidor");
                    } else {
                        Log.d("FCM", "Error al guardar el token en el servidor");
                    }
                },
                error -> {
                    // Manejo de errores en la solicitud
                    Log.e("FCM", "Error de conexión o en la solicitud: " + error.getMessage());
                }) {
            @Override
            public byte[] getBody() {
                return parametros.toString().getBytes(StandardCharsets.UTF_8);
            }

            @Override
            public String getBodyContentType() {
                return "application/json; charset=UTF-8";
            }
        };

        // Agregar la solicitud a la cola de Volley
        RequestQueue requestQueue = Volley.newRequestQueue(this);
        requestQueue.add(stringRequest);
    }

    private int obtenerIdPaciente() {
        // Este es solo un ejemplo, deberías obtener el ID del paciente de donde lo tengas guardado
        SharedPreferences sharedPreferences = getSharedPreferences("MyAppPrefs", MODE_PRIVATE);
        return sharedPreferences.getInt("idPaciente", -1);  // Devuelve -1 si no existe un idPaciente
    }*/


    private void showCustomToast(String message) {
        // Inflar el diseño del toast personalizado
        View toastView = getLayoutInflater().inflate(R.layout.custom_toast, null);
        TextView toastText = toastView.findViewById(R.id.toast_text);

        // Configurar el mensaje y el icono del toast
        toastText.setText(message);

        // Crear y mostrar el toast personalizado
        Toast toast = new Toast(getApplicationContext());
        toast.setDuration(Toast.LENGTH_SHORT);
        toast.setView(toastView);
        toast.show();
    }

    // Función para cargar las actividades de la fecha seleccionada
    private void cargarActividades(String fecha) {
        // Mostrar el ProgressDialog mientras se carga la información
        progressDialog.show();

        // Ejecutar la tarea en segundo plano para consultar las actividades
        new CargarActividadesTask().execute(fecha);
    }

    private class CargarActividadesTask extends AsyncTask<String, Void, String> {

        @Override
        protected String doInBackground(String... params) {
            String fecha = params[0];
            String urlString = "https://orangered-guanaco-980027.hostingersite.com/obtener_actividades.php?fechaActividad=" + fecha + "&idPaciente=" + idUsuario; // Pasar idUsuario
            Log.d("Request URL", urlString);
            try {
                URL url = new URL(urlString);
                HttpURLConnection urlConnection = (HttpURLConnection) url.openConnection();
                urlConnection.setRequestMethod("GET");
                InputStreamReader reader = new InputStreamReader(urlConnection.getInputStream());

                int data = reader.read();
                StringBuilder result = new StringBuilder();
                while (data != -1) {
                    result.append((char) data);
                    data = reader.read();
                }

                return result.toString();
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        }

        @Override
        protected void onPostExecute(String result) {
            progressDialog.dismiss();

            Log.d("Server Response", result);

            if (result != null) {
                try {
                    // Aquí directamente tratamos la respuesta como un JSONArray
                    JSONArray actividades = new JSONArray(result);

                    if (actividades.length() > 0) {
                        mostrarActividades(actividades);
                    } else {
                        showCustomToast("No hay actividades para esta fecha");
                    }

                } catch (Exception e) {
                    e.printStackTrace();
                    showCustomToast("No hay actividades para esta fecha");
                }
            } else {
                Toast.makeText(ActividadPrincipalPaciente.this, "No hay conexión a internet", Toast.LENGTH_SHORT).show();
            }
        }

    }



    // Función para mostrar las actividades en un diálogo
    private void mostrarActividades(JSONArray actividades) {
        StringBuilder actividadesTexto = new StringBuilder();
        try {
            for (int i = 0; i < actividades.length(); i++) {
                JSONObject actividad = actividades.getJSONObject(i);
                actividadesTexto.append("Descripción: ").append(actividad.getString("descripcionActividad"))
                        .append("\nHora: ").append(actividad.getString("horainicio"))
                        .append("\n\n");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        new AlertDialog.Builder(ActividadPrincipalPaciente.this)
                .setTitle("Actividades Programadas")
                .setMessage(actividadesTexto.toString())
                .setPositiveButton("OK", (dialog, which) -> dialog.dismiss())
                .show();
    }
}

