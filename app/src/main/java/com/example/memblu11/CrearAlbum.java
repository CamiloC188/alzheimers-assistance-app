package com.example.memblu11;

import android.os.AsyncTask;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.io.BufferedWriter;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;

public class CrearAlbum extends AppCompatActivity {

    private EditText edittextAlbumName;
    private Button buttonCreateAlbum;
    private int idUsuario; // ID del usuario o paciente

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_crear_album);

        // Inicializa los elementos de la UI
        edittextAlbumName = findViewById(R.id.edittext_album_name);
        buttonCreateAlbum = findViewById(R.id.button_create_album);

        // Obtener el ID del usuario desde SharedPreferences o alguna fuente
        idUsuario = getSharedPreferences("MyAppPrefs", MODE_PRIVATE).getInt("idUsuario", -1);

        // Evento para crear el álbum cuando se presione el botón
        buttonCreateAlbum.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String albumName = edittextAlbumName.getText().toString().trim();

                if (!albumName.isEmpty()) {
                    // Llamar a la tarea asíncrona para enviar los datos
                    new CrearAlbumTask().execute(albumName, String.valueOf(idUsuario));
                } else {
                    Toast.makeText(CrearAlbum.this, "Por favor, ingresa un nombre para el álbum", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    // Tarea asíncrona para enviar los datos del álbum al servidor
    private class CrearAlbumTask extends AsyncTask<String, Void, String> {

        @Override
        protected String doInBackground(String... params) {
            String albumName = params[0];
            String idUsuario = params[1];

            try {
                // URL del script PHP
                URL url = new URL("https://orangered-guanaco-980027.hostingersite.com/crear_album.php");

                // Configurar la conexión
                HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                conn.setRequestMethod("POST");
                conn.setDoOutput(true);
                conn.setDoInput(true);

                // Preparar los datos para enviar
                OutputStream os = conn.getOutputStream();
                BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(os, "UTF-8"));
                String data = URLEncoder.encode("nombreAlbum", "UTF-8") + "=" + URLEncoder.encode(albumName, "UTF-8") + "&"
                        + URLEncoder.encode("idUsuario", "UTF-8") + "=" + URLEncoder.encode(idUsuario, "UTF-8");

                writer.write(data);
                writer.flush();
                writer.close();
                os.close();

                // Verificar la respuesta del servidor
                int responseCode = conn.getResponseCode();
                if (responseCode == HttpURLConnection.HTTP_OK) {
                    return "Álbum creado exitosamente";
                } else {
                    return "Error en el servidor";
                }

            } catch (Exception e) {
                e.printStackTrace();
                return "Error: " + e.getMessage();
            }
        }

        @Override
        protected void onPostExecute(String result) {
            // Mostrar el resultado al usuario
            Toast.makeText(CrearAlbum.this, result, Toast.LENGTH_SHORT).show();
        }
    }
}
