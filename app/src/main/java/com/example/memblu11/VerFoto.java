package com.example.memblu11;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.bumptech.glide.Glide;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class VerFoto extends AppCompatActivity {
    private ImageView imageView, deletePhoto;
    private Button buttonAddNote;
    private TextView noteTextView;
    private String rutaFoto;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ver_foto);

        imageView = findViewById(R.id.imageView);
        buttonAddNote = findViewById(R.id.buttonAddNote);
        noteTextView = findViewById(R.id.noteTextView);
        deletePhoto = findViewById((R.id.deletephoto));

        Intent intent = getIntent();
        rutaFoto = intent.getStringExtra("rutaFoto");

        if (rutaFoto != null) {
            Glide.with(this)
                    .load(rutaFoto)
                    .into(imageView);
            obtenerNotaDeServidor();
        }

        deletePhoto.setOnClickListener(v -> showDeleteConfirmationDialog());
        buttonAddNote.setOnClickListener(v -> showAddNoteDialog());
    }

    private void showCustomToast(String message) {
        // Inflar el diseño del toast personalizado
        View toastView = getLayoutInflater().inflate(R.layout.custom_toast, null);
        TextView toastText = toastView.findViewById(R.id.toast_text);;

        // Configurar el mensaje y el icono del toast
        toastText.setText(message);

        // Crear y mostrar el toast personalizado
        Toast toast = new Toast(getApplicationContext());
        toast.setDuration(Toast.LENGTH_SHORT);
        toast.setView(toastView);
        toast.show();
    }

    // Método para manejar la selección de la foto (por ejemplo, en un RecyclerView o ListView)
    private void onPhotoSelected(String fotoSeleccionada) {
        this.rutaFoto = fotoSeleccionada; // Asigna la ruta de la foto seleccionada
        showDeleteConfirmationDialog(); // Muestra el diálogo de confirmación
    }

    // Método para mostrar el diálogo de confirmación
    private void showDeleteConfirmationDialog() {
        new AlertDialog.Builder(this)
                .setTitle("Eliminar Foto")
                .setMessage("¿Seguro que deseas eliminar la foto?")
                .setPositiveButton("Sí", (dialog, which) -> {
                    // Llama al método eliminarFoto con la rutaFoto correcta
                    eliminarFoto(rutaFoto);
                })
                .setNegativeButton("No", (dialog, which) -> dialog.dismiss())
                .show();
    }

    private void eliminarFoto(String rutaFoto) {
        // Asegúrate de que la ruta tenga el prefijo './'
        String rutaRelativa = "./" + rutaFoto.replace("https://orangered-guanaco-980027.hostingersite.com/", ""); // Cambiar a la ruta relativa correcta
        Log.d("EliminarFoto", "Ruta de la foto (relativa): " + rutaRelativa);

        // URL del script PHP
        String url = "https://orangered-guanaco-980027.hostingersite.com/eliminar_foto.php";

        // Crear el objeto de solicitud
        StringRequest stringRequest = new StringRequest(Request.Method.POST, url,
                response -> {
                    // Manejar la respuesta del servidor
                    Log.d("EliminarFoto", "Respuesta: " + response);
                    try {
                        JSONObject jsonResponse = new JSONObject(response);
                        String status = jsonResponse.getString("status");
                        String message = jsonResponse.getString("message");

                        if ("success".equals(status)) {
                            // La foto se eliminó con éxito
                            Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
                            // Aquí puedes actualizar la vista para reflejar la eliminación
                        } else {
                            // Hubo un error al eliminar
                            Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
                        }
                    } catch (JSONException e) {
                        e.printStackTrace();
                        Toast.makeText(this, "Error al procesar la respuesta del servidor.", Toast.LENGTH_SHORT).show();
                    }
                },
                error -> {
                    // Manejar errores
                    Log.e("EliminarFoto", "Error: " + error.toString());
                    Toast.makeText(this, "Error al realizar la solicitud de eliminación.", Toast.LENGTH_SHORT).show();
                }) {
            @Override
            protected Map<String, String> getParams() {
                Map<String, String> params = new HashMap<>();
                params.put("rutaFoto", rutaRelativa); // Envía la ruta relativa con el prefijo './'
                return params;
            }
        };

        // Añadir la solicitud a la cola de solicitudes
        RequestQueue requestQueue = Volley.newRequestQueue(this);
        requestQueue.add(stringRequest);
    }




    private void showAddNoteDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Añadir Nota");

        final EditText input = new EditText(this);
        input.setHint("Escribe tu nota aquí...");
        builder.setView(input);

        builder.setPositiveButton("Guardar", (dialog, which) -> {
            String nota = input.getText().toString();
            if (!nota.isEmpty()) {
                guardarNotaEnServidor(nota);
            } else {
                Toast.makeText(this, "La nota no puede estar vacía.", Toast.LENGTH_SHORT).show();
            }
        });
        builder.setNegativeButton("Cancelar", (dialog, which) -> dialog.cancel());
        builder.show();
    }

    private void obtenerNotaDeServidor() {
        if (rutaFoto == null || rutaFoto.isEmpty()) {
            Toast.makeText(this, "Ruta de la foto no válida.", Toast.LENGTH_SHORT).show();
            return;
        }
        String rutaRelativa = rutaFoto.replace("https://orangered-guanaco-980027.hostingersite.com/", "");
        new ObtenerNotaTask().execute(rutaRelativa);
    }

    private class ObtenerNotaTask extends AsyncTask<String, Void, String> {
        @Override
        protected String doInBackground(String... params) {
            String rutaFoto = params[0];
            String urlServidor = "https://orangered-guanaco-980027.hostingersite.com/obtener_nota.php";
            StringBuilder response = new StringBuilder();

            try {
                URL url = new URL(urlServidor);
                HttpURLConnection connection = (HttpURLConnection) url.openConnection();
                connection.setRequestMethod("POST");
                connection.setDoOutput(true);
                connection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");

                OutputStream os = connection.getOutputStream();
                BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(os, "UTF-8"));
                String data = URLEncoder.encode("rutaFoto", "UTF-8") + "=" + URLEncoder.encode(rutaFoto, "UTF-8");
                writer.write(data);
                writer.flush();
                writer.close();
                os.close();

                int responseCode = connection.getResponseCode();
                if (responseCode == HttpURLConnection.HTTP_OK) {
                    BufferedReader reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));
                    String line;
                    while ((line = reader.readLine()) != null) {
                        response.append(line);
                    }
                    reader.close();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            return response.toString();
        }

        @Override
        protected void onPostExecute(String result) {
            try {
                JSONObject jsonResponse = new JSONObject(result);
                if (jsonResponse.has("nota")) {
                    String nota = jsonResponse.getString("nota");
                    noteTextView.setText(nota);
                } else {
                    String error = jsonResponse.getString("error");
                    Toast.makeText(VerFoto.this, error, Toast.LENGTH_SHORT).show();
                }
            } catch (JSONException e) {
                e.printStackTrace();
                Toast.makeText(VerFoto.this, "Error al procesar la respuesta.", Toast.LENGTH_SHORT).show();
            }
        }
    }

    private void guardarNotaEnServidor(String nota) {
        if (rutaFoto == null || rutaFoto.isEmpty()) {
            Toast.makeText(this, "Ruta de la foto no válida.", Toast.LENGTH_SHORT).show();
            return;
        }
        String rutaRelativa = rutaFoto.replace("https://orangered-guanaco-980027.hostingersite.com/", "");
        Log.d("GuardarNota", "Enviando nota: " + nota + ", rutaFoto (relativa): " + rutaRelativa);
        new GuardarNotaTask().execute(nota, rutaRelativa);
    }

    private class GuardarNotaTask extends AsyncTask<String, Void, String> {
        private String nota;

        @Override
        protected String doInBackground(String... params) {
            nota = params[0];
            String rutaFoto = params[1];
            String urlServidor = "https://orangered-guanaco-980027.hostingersite.com/guardar_nota.php";

            try {
                URL url = new URL(urlServidor);
                HttpURLConnection connection = (HttpURLConnection) url.openConnection();
                connection.setRequestMethod("POST");
                connection.setDoOutput(true);
                connection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");

                OutputStream os = connection.getOutputStream();
                BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(os, "UTF-8"));
                String data = URLEncoder.encode("nota", "UTF-8") + "=" + URLEncoder.encode(nota, "UTF-8") + "&" +
                        URLEncoder.encode("rutaFoto", "UTF-8") + "=" + URLEncoder.encode(rutaFoto, "UTF-8");
                writer.write(data);
                writer.flush();
                writer.close();
                os.close();

                int responseCode = connection.getResponseCode();
                if (responseCode == HttpURLConnection.HTTP_OK) {
                    return "Nota guardada exitosamente.";
                } else {
                    return "Error al guardar la nota. Código de respuesta: " + responseCode;
                }
            } catch (Exception e) {
                e.printStackTrace();
                return "Error al conectar con el servidor. Detalle: " + e.getMessage();
            }
        }

        @Override
        protected void onPostExecute(String result) {
            Toast.makeText(VerFoto.this, result, Toast.LENGTH_SHORT).show();
            if (result.equals("Nota guardada exitosamente.")) {
                noteTextView.setText(nota);
            }
        }
    }
}
